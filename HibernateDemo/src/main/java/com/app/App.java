
package com.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.app.entity.Student;

public class App {

    public static void main(String[] args) {

        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        configuration.addAnnotatedClass(Student.class);

        try (SessionFactory factory = configuration.buildSessionFactory();
             Session session = factory.openSession()) {

            Transaction transaction = session.beginTransaction();

            Student student = new Student("Aniket", "Patil");

            session.persist(student);

            transaction.commit();

            System.out.println("Student inserted successfully!");
            System.out.println(student);
        }
    }
}
