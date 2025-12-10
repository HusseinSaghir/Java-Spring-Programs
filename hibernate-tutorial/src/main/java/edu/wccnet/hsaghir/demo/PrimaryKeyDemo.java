package edu.wccnet.hsaghir.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import edu.wccnet.hsaghir.demo.entity.Student;

public class PrimaryKeyDemo {

	public static void main(String[] args) {
		
		SessionFactory factory = new Configuration()
				.configure("hibernate.cfg.xml")
				.addAnnotatedClass(Student.class)
				.buildSessionFactory();

Session session = factory.getCurrentSession();

try {

//Create 3 student objects
System.out.println("Creating 3 new student objects...");
Student tempStudent1 = new Student("Nora", "Berg", "nora@hate2code.com");
Student tempStudent2 = new Student("Walter", "Filler", "walta@ok2code.com");
Student tempStudent3 = new Student("Pete", "Walas", "pete@alright2code.com");

//Start a transaction
session.beginTransaction();

//Save the student objects
System.out.println("Saving the students...");
session.persist(tempStudent1);
session.persist(tempStudent2);
session.persist(tempStudent3);


//Commit transaction
session.getTransaction().commit();

System.out.println("Done!");

} finally {
factory.close();
}

	}

}
