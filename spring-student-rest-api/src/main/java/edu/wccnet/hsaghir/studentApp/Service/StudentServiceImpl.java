package edu.wccnet.hsaghir.studentApp.Service;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.wccnet.hsaghir.studentApp.controller.StudentNotFoundException;
import edu.wccnet.hsaghir.studentApp.dao.StudentDAO;
import edu.wccnet.hsaghir.studentApp.entity.Student;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentDAO studentDAO;
	
	@Override
	@Transactional
	public List<Student> getStudents() {
		// TODO Auto-generated method stub
		return studentDAO.getStudent();
	}

	@Override
	@Transactional
	public void saveStudent(Student theStudent) {
		// TODO Auto-generated method stub
		studentDAO.saveStudent(theStudent);
		
	}
	
	@Override
	@Transactional
	public Student getStudent(int id) {
		
		Student student = studentDAO.getStudent(id);
		
		if (student == null) {
			throw new StudentNotFoundException("Student id not found. Id: " + id);
		}
		
		return studentDAO.getStudent(id);
	}

	@Override
	public void deleteStudent(int id) {
		
		Student student = studentDAO.getStudent(id);
		
		if (student == null) {
			throw new StudentNotFoundException("Student id not found. Id: " + id);
		}
		
		studentDAO.deleteStudent(id);
		
	}

}
