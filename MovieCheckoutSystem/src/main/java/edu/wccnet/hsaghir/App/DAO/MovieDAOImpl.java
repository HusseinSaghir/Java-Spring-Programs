package edu.wccnet.hsaghir.App.DAO;

import edu.wccnet.hsaghir.App.Entity.Movie;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class MovieDAOImpl implements MovieDAO {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    @Override
    public List<Movie> getAllMovies() {
        Session session = sessionFactory.getCurrentSession();
        Query<Movie> query = session.createQuery("from Movie order by title", Movie.class);
        return query.getResultList();
    }
    
    @Override
    public Movie getMovieById(int id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(Movie.class, id);
    }
    
    @Override
    public Movie getMovieByTitle(String title) {
        Session session = sessionFactory.getCurrentSession();
        Query<Movie> query = session.createQuery("from Movie where title = :title", Movie.class);
        query.setParameter("title", title);
        List<Movie> movies = query.getResultList();
        return movies.isEmpty() ? null : movies.get(0);
    }
    
    @Override
    public List<Movie> searchMovies(String keyword) {
        Session session = sessionFactory.getCurrentSession();
        Query<Movie> query = session.createQuery(
            "from Movie where lower(title) like :keyword or lower(description) like :keyword", 
            Movie.class);
        query.setParameter("keyword", "%" + keyword.toLowerCase() + "%");
        return query.getResultList();
    }
    
    @Override
    public void saveMovie(Movie movie) {
        Session session = sessionFactory.getCurrentSession();
        session.save(movie);
    }
    
    @Override
    public void updateMovie(Movie movie) {
        Session session = sessionFactory.getCurrentSession();
        session.update(movie);
    }
}