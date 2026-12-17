
package com.app;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.app.entity.Student;

public class App {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);

		// Create SessionFactory
		SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Student.class)
				.buildSessionFactory();

		// Create Session
		Session session = factory.openSession();

		// Begin Transaction
		session.beginTransaction();
		
		
		// HQL - Hibernate Query Language

		Query<Student> query = session.createQuery("FROM Student", Student.class);

		List<Student> list = query.getResultList();

		list.forEach(x -> System.out.println(x));
		
		
//		//update Student
//		System.out.println("Enter Student RollNo: ");
//		int rn = s.nextInt();
//		Student student = session.get(Student.class, rn);
//		System.out.println(student);
//		student.setFirstName("preeti");
//		student.setLastName("patil");
//		session.merge(student);
		
		
//		  // Delete Session 
//		  System.out.println("Enter Student RollNo: ");
//		  
//		  int rn = s.nextInt();
//		  
//		  Student student = session.get(Student.class, rn);
//		  
//		  if (student != null) {
//		  
//		  System.out.println(student);
//		  
//		  session.remove(student);
//		  
//		  System.out.println("Student with " + student.getRollNo() + " deleted");
//		  
//		  } else {
//		  
//		  System.out.println("Student Not Found!");
//		  
//		  }
		 

		
		 // Create Student Object 
//		Student s1 = new Student();
//		s1.setFirstName("Pooja"); 
//		s1.setLastName("patil");
//		session.persist(s1);
		  
		 
		// Commit Transaction
		session.getTransaction().commit();

		// Close Session
		session.close();

		// Close Factory
		factory.close();
		System.out.println("Student");

		s.close();

	}

}
