package com.app.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import com.app.model.*;
import java.util.List;


public class BookDAO {
	private static 	SessionFactory sessionFactory = null;
	private static Session session = null;
	
	public static Session getSession() {

	    if (sessionFactory == null) {
	        sessionFactory = new Configuration()
	                .configure("hibernate.cfg.xml")
	                .addAnnotatedClass(Book.class)
	                .buildSessionFactory();
	    }

	    return sessionFactory.openSession();
	}
	
    public static int saveBook(Book b) {
    	session = getSession();
    	session.beginTransaction();
    	int i =(int) session.save(b);
    	System.out.println(" := " +i);
    	session.getTransaction().commit();
    //	closeSession();
    	return i;
    }

	private static void closeSession() {
		session.close();
	
	}
	
	public static List<Book>getAllBooks(){
		session = getSession();

	        List<Book> list = session.createQuery("from Book").getResultList();

	        System.out.println("list : " + list);
            
	        closeSession();
	        return list;

	    
	}
	public static Book getBookById(int id) {
		session = getSession();
		 Book b = session.createQuery("from Book where id = :id", Book.class).setParameter("id", id).uniqueResult();
		 System.out.println("b : " + b);
		 closeSession();
		 return b;
	     

	}

}
