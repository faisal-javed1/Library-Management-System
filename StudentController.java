package controller;

import model.Student;
import dao.StudentDAO;
import java.util.List;

public class StudentController {
    private StudentDAO studentDAO;

    public StudentController() {
        this.studentDAO = new StudentDAO();
    }

    public List<Student> getAllStudents() {
        return studentDAO.getAllStudents();
    }

    public void addStudent(String name, int age) {
        Student student = new Student(0, name, age);
        studentDAO.addStudent(student);
    }
}
