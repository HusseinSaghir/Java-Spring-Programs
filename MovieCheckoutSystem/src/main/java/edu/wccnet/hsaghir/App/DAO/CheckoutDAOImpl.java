package edu.wccnet.hsaghir.App.DAO;

import edu.wccnet.hsaghir.App.Entity.Checkout;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class CheckoutDAOImpl implements CheckoutDAO {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    @Override
    public void saveCheckout(Checkout checkout) {
        Session session = sessionFactory.getCurrentSession();
        session.save(checkout);
    }
    
    @Override
    public void updateCheckout(Checkout checkout) {
        Session session = sessionFactory.getCurrentSession();
        session.update(checkout);
    }
    
    @Override
    public List<Checkout> getCheckoutHistoryByCustomerId(int customerId) {
        Session session = sessionFactory.getCurrentSession();
        Query<Checkout> query = session.createQuery(
            "from Checkout where customer.id = :customerId order by checkoutDate desc", 
            Checkout.class);
        query.setParameter("customerId", customerId);
        return query.getResultList();
    }
    
    @Override
    public List<Checkout> getActiveCheckoutsByCustomerId(int customerId) {
        Session session = sessionFactory.getCurrentSession();
        Query<Checkout> query = session.createQuery(
            "from Checkout where customer.id = :customerId and isReturned = false", 
            Checkout.class);
        query.setParameter("customerId", customerId);
        return query.getResultList();
    }
    
    @Override
    public Checkout getActiveCheckout(int customerId, int movieId) {
        Session session = sessionFactory.getCurrentSession();
        Query<Checkout> query = session.createQuery(
            "from Checkout where customer.id = :customerId and movie.id = :movieId and isReturned = false", 
            Checkout.class);
        query.setParameter("customerId", customerId);
        query.setParameter("movieId", movieId);
        List<Checkout> checkouts = query.getResultList();
        return checkouts.isEmpty() ? null : checkouts.get(0);
    }
}