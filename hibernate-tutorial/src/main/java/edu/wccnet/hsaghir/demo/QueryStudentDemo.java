package edu.wccnet.hsaghir.demo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import edu.wccnet.hsaghir.demo.entity.Student;

public class QueryStudentDemo {

	public static void main(String[] args) {
		

		SessionFactory factory = new Configuration()
								.configure("hibernate.cfg.xml")
								.addAnnotatedClass(Student.class)
								.buildSessionFactory();
		
		Session session = factory.getCurrentSession();
		
		try {
			
			
			
			//Start a transaction
			session.beginTransaction();
			
			//Query students
			List<Student> theStudents = session.createQuery("from Student").list();
			
			//display the student
			displayStudents(theStudents);
			
			//Specific query
			theStudents = session.createQuery("from Student s where s.lastName='Duck'").list();
			
			//Display specifics students
			System.out.println("\n\nStudents who have last name of Duck");
			displayStudents(theStudents);
			
			//Commit transaction
			session.getTransaction().commit();
			
			System.out.println("Done!");
			
		} finally {
			factory.close();
		}
	}

	private static void displayStudents(List<Student> theStudents) {
		for (Student tempStudent : theStudents) {
			System.out.println(tempStudent);
		}
	}

}
