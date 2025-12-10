package edu.wccnet.hsaghir.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import edu.wccnet.hsaghir.demo.entity.Student;

public class DeleteStudentDemo {

	public static void main(String[] args) {
		

		SessionFactory factory = new Configuration()
								.configure("hibernate.cfg.xml")
								.addAnnotatedClass(Student.class)
								.buildSessionFactory();
		
		Session session = factory.getCurrentSession();
		
		try {
			
			int studentID = 1;	
		
			//Get a new session and start transaction
			session = factory.getCurrentSession();
			session.beginTransaction();
			
			//Retrieve student based on ID
			System.out.println("\nGetting student with ID:" + studentID);
			Student myStudent = session.get(Student.class, studentID);	
			
			//Delete Student
			System.out.println("Deleting Student: "+ myStudent);
			session.remove(myStudent);
			
			//Commit the transaction
			session.getTransaction().commit();
			
			
			System.out.println("Done!");
			
		} finally {
			factory.close();
		}
	}

}
