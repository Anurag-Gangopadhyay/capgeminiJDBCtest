package dao;

import model.Student;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

public class StudentDAOImpl implements StudentDAO {

	private final String URL = "jdbc:postgresql://localhost:5432/studentDB";
	private final String USER = "postgres";
	private final String PASSWORD = "root";

	private Connection getConnection() throws SQLException {
	    try {
	        Class.forName("org.postgresql.Driver");
	    } catch (ClassNotFoundException e) {
	        e.printStackTrace();
	    }
	    return DriverManager.getConnection(URL, USER, PASSWORD);
	}

    @Override
    public void addStudent(Student student) {
        String sql = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, student.getId());
            ps.setString(2, student.getName());
            ps.setString(3, student.getEmail());
            ps.setInt(4, student.getAge());
            ps.setString(5, student.getMobile());

            ps.executeUpdate();
            System.out.println("Student Added Successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Student> viewAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student s = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getInt("age"),
                        rs.getString("mobile")
                );
                list.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public void updateStudent(String mobile, String newEmail) {

        String sql = "UPDATE students SET email = ? WHERE mobile = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newEmail);
            ps.setString(2, mobile);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Email Updated Successfully!");
            else
                System.out.println("No student found with this mobile number.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Student Deleted Successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}