package com.app;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.app.entity.Student;



/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
      //create object of session factory
    	SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Student.class).buildSessionFactory();
      
    	//2.create session
    	Session session = factory.openSession();
    	
    	//3.begin transaction
    	Transaction t = session.beginTransaction();
    	//session.beginTransaction();
    	
    	//4.Persist(save)
    	Student s = new Student();
    	s.setFirstName("Vishesh");
    	s.setLastName("Mane");
    	session.save(s);
    	session.persist(s);  
    	
    	//update student
    	
//    	System.out.println("Enter Student rollNo:");
//    	int rn = sc.nextInt();
//    	Student student = session.get(Student.class, rn);
//    	System.out.println(student);
//    	student.setFirstName("preeti");
//    	student.setLastName("Patil");
//    	session.merge(student);
    	
    	//delete student   	
//    	System.out.println("Enter Student RollNo:");
//    	int rn = sc.nextInt();
//    	Student student = session.get(Student.class, rn);
//    	System.out.println(student);
//    	session.remove(student);
//    	System.out.println("Student with"+student.getRollNo()+"delete");
    	
   //HQL-Hibernate Quuery Language
//    	Query<Student>query = session.createQuery("from Student");
//    	List<Student>list = query.getResultList();
//    	list.forEach(x->System.out.print(x));
    //	session.createQuery("from Student").getResultList().forEach(x->System.out.println(x));
    	
    	Query<Student>query = session.createQuery("from Student where lastName=:lname");
    	query.setParameter("lname","Jadhav");
    	query.getResultList().forEach(x->System.out.println(x));
    	
    	
    	//5.commit transaction
    	session.getTransaction().commit();
    	//t.commit();
    	
    	//6.close session n sessionFactory object
    	session.close();
    	factory.close();
    	
    	
    	
    	
    }
}
