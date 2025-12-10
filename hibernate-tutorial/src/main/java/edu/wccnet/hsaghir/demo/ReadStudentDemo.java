package edu.wccnet.hsaghir.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import edu.wccnet.hsaghir.demo.entity.Student;

public class ReadStudentDemo {

	public static void main(String[] args) {
		

		SessionFactory factory = new Configuration()
								.configure("hibernate.cfg.xml")
								.addAnnotatedClass(Student.class)
								.buildSessionFactory();
		
		Session session = factory.getCurrentSession();
		
		try {
			
			//Create student object
			System.out.println("Creating new student object...");
			Student tempStudent = new Student("Daffy", "Duck", "Daffy@meh2code.com");
			
			//Start a transaction
			session.beginTransaction();
			
			//Save the student object
			System.out.println("Saving the student...");
			System.out.println(tempStudent);
			session.persist(tempStudent);
			
			
			//Commit transaction
			session.getTransaction().commit();
			
			
			//Find out the students id Primary key
			System.out.println("Saved student. Generated ID: "+ tempStudent.getId() );
			
			//Get a new session and start transaction
			session = factory.getCurrentSession();
			session.beginTransaction();
			
			//Retrieve student based on ID
			System.out.println("\nGetting student with ID:" + tempStudent.getId());
			Student myStudent = session.get(Student.class, tempStudent.getId());	
			System.out.println("Get Complete: "+ myStudent);
			
			//Commit the transaction
			session.getTransaction().commit();
					
			System.out.println("Done!");
			
		} finally {
			factory.close();
		}
	}

}
