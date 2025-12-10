package edu.wccnet.hsaghir.studentApp.dao;

import java.util.List;

import edu.wccnet.hsaghir.studentApp.entity.Student;

public interface StudentDAO {

	public List<Student> getStudent();

	public void saveStudent(Student theStudent);

	public Student getStudent(int id);

	public void deleteStudent(int id);
	
	
}
