package edu.wccnet.hsaghir.studentApp.Service;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;

import edu.wccnet.hsaghir.studentApp.entity.Student;

public interface StudentService {

	public List<Student> getStudents();

	public void saveStudent(Student theStudent);

	public Student getStudent(int id);

	public void deleteStudent(int id);
}
