package dao;


import model.Student;
import java.util.List;

public interface StudentDAO {

    void addStudent(Student student);
    List<Student> viewAllStudents();
    void updateStudent(String mobile, String email);
    void deleteStudent(int id);
}
