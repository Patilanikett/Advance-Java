package com.app.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.app.model.Book;

public class BookDAO {
	private static SessionFactory sessionFactory = null;
	private static Session session = null;
	
	public static Session getSession() {
		sessionFactory = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Book.class).buildSessionFactory();
		session = sessionFactory.openSession();
		return session;
		
	}
	
	public static int saveBook(Book b) {
		
		session=getSession();
		session.beginTransaction();
		int i = (int) session.save(b);
		System.out.println("i= "+i);
		session.getTransaction().commit();
		destroy();
		return i;
		
	}
	
	public static void destroy() {
		session.close();
		sessionFactory.close();
	}
	
	public static List<Book> getAllBook(){
		
		session = getSession();
		List<Book> list = session.createQuery("from Book").getResultList();
		System.out.println("List= "+list);
		destroy();
		return list;
		
	}
	
	public static Book getBookById(int id) {
		session = getSession();
		Book b = session.get(Book.class, id);
		destroy();
		return b;
		
	}
	
	public static int editBook(Book b) {
		session = getSession();
		session.beginTransaction();
		Book book = session.get(Book.class, b.getId());
		if(book != null) {
			book.setBookName(b.getBookName());
			book.setBookAuthor(b.getBookAuthor());
			book.setBookPrice(b.getBookPrice());
			session.getTransaction().commit();
			destroy();
			return 1;
		}
		session.getTransaction().rollback();
		destroy();
		return 0;
	}
	
	public static int deleteBook(int id) {
		session = getSession();
		session.beginTransaction();
		Book b = session.get(Book.class, id);
		if(b != null) {
			session.remove(b);
			session.getTransaction().commit();
			destroy();
			return 1;
			
		}
		session.beginTransaction().commit();
		destroy();
		return 0;
	}
	
	
	
}
