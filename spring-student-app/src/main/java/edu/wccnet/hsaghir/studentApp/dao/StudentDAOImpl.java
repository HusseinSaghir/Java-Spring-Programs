package edu.wccnet.hsaghir.studentApp.dao;

import java.util.List;

import javax.transaction.Transactional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.hibernate.query.Query;



import edu.wccnet.hsaghir.studentApp.entity.Student;




@Repository
public class StudentDAOImpl implements StudentDAO {
	
	@Autowired
	private SessionFactory sessionFactory;

	@Override
	@Transactional
	public List<Student> getStudent() {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Query<Student> query = session.createQuery("from Student order by lastName",
													Student.class);
		return query.getResultList();
	}

	@Override
	public void saveStudent(Student theStudent) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		//session.save(theStudent);
		session.saveOrUpdate(theStudent);
	}

	@Override
	@Transactional
	public Student getStudent(int id) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		return session.get(Student.class, id);
	}

	@Override
	@Transactional
	public void deleteStudent(int id) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Query query = session.createQuery("delete from Student where id = :id");
		query.setParameter("id", id);
		query.executeUpdate();
		
	}

}
