package dao;

import model.Student;
import java.util.List;

public class StudentDAOImpl2 implements StudentDAO {

    @Override
    public void addStudent(Student student) {
        System.out.println("Second Implementation - Add Student");
    }

    @Override
    public List<Student> viewAllStudents() {
        System.out.println("Second Implementation - View Students");
        return null;
    }

    @Override
    public void updateStudent(String mobile,String email) {
        System.out.println("Second Implementation - Update Student");
    }

    @Override
    public void deleteStudent(int id) {
        System.out.println("Second Implementation - Delete Student");
    }
}
