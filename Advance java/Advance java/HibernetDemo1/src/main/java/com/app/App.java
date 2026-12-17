package com.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.app.entity.Instructor;
import com.app.entity.InstructorDetails;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	
    	SessionFactory sessionFactory = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Instructor.class).addAnnotatedClass(InstructorDetails.class).buildSessionFactory();
    	Session session = sessionFactory.openSession();
    	session.beginTransaction();
    	
    	InstructorDetails instructorDetails = new InstructorDetails("java.com", "Reading");
    	
    	Instructor instructor = new Instructor("Rahul", "pawar", "rahul@gmail.com",instructorDetails);
    	
    	session.persist(instructor);
    	session.getTransaction().commit();
    	session.close();
    	sessionFactory.close();
    	
    	
    }
}
