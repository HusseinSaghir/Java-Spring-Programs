package edu.wccnet.hsaghir.pizzaApp.dao;

import java.util.List;

import javax.transaction.Transactional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import edu.wccnet.hsaghir.pizzaApp.entity.Order;

@Repository
public class OrderDAOImpl implements OrderDAO {
	
	@Autowired
	private SessionFactory sessionFactory;

	@Override
	@Transactional
	public List<Order> getOrders() {
		Session session = sessionFactory.getCurrentSession();
		Query<Order> query = session.createQuery("from Order order by orderDate desc", Order.class);
		return query.getResultList();
	}

	@Override
	public void saveOrder(Order theOrder) {
		Session session = sessionFactory.getCurrentSession();
		session.saveOrUpdate(theOrder);
	}

	@Override
	@Transactional
	public Order getOrder(int id) {
		Session session = sessionFactory.getCurrentSession();
		return session.get(Order.class, id);
	}

	@Override
	@Transactional
	public void deleteOrder(int id) {
		Session session = sessionFactory.getCurrentSession();
		Query query = session.createQuery("delete from Order where id = :id");
		query.setParameter("id", id);
		query.executeUpdate();
	}
}