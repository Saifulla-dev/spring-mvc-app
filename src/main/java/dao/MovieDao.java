package dao;


import java.util.List;

import org.springframework.stereotype.Component;

import entity.Movie;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

@Component
public class MovieDao {

	EntityManagerFactory factory = Persistence.createEntityManagerFactory("dev");
	EntityManager em = factory.createEntityManager();
	EntityTransaction et = em.getTransaction();
	
	
	public void save(Movie movie) {
		et.begin();
		em.persist(movie);
		et.commit();
	}


	public List <Movie> fetchMovies() {
		
		// TODO Auto-generated method stub
		return em.createNativeQuery("select * from movie", Movie.class).getResultList();
		
	}
	
	public Movie findById(long id) {
		return em.find(Movie.class, id);
	}
	
	public void deleteById(long id) {
		Movie movie = findById(id) ;
		et.begin();
		em.remove(movie);
		et.commit();	
	}


	public void update(Movie movie) {
		// TODO Auto-generated method stub
		et.begin();
		em.merge(movie);
		et.commit();
		
	}
	
	
	
	
	
	
}
