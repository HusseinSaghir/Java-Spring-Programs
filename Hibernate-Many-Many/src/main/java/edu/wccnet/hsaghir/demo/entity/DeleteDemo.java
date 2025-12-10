package edu.wccnet.hsaghir.demo.entity;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class DeleteDemo {
	
	public static void main(String[] args) {
		
		SessionFactory factory = new Configuration()
				.configure("hibernate.cfg.xml")
				.addAnnotatedClass(College.class)
				.addAnnotatedClass(Company.class)
				.addAnnotatedClass(Campus.class).buildSessionFactory();
		Session session = factory.getCurrentSession();
		
		try {
			session.beginTransaction();


			Company canvas = session.get(Company.class, 3);
			
			
			
			//session remove
			session.remove(canvas);
			session.getTransaction().commit();
			
		} finally {
			session.close();
			factory.close();
		}
	}

}
