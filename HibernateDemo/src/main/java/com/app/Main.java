
package com.app;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.app.entity.Student;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Student.class)
                .buildSessionFactory();

        boolean running = true;

        while (running) {

            System.out.println("\n===== STUDENT CRUD MENU =====");
            System.out.println("1. Create Student");
            System.out.println("2. Read Student");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            try (Session session = factory.openSession()) {

                Transaction tx = null;

                try {

                    switch (choice) {

                        case 1:
                            tx = session.beginTransaction();

                            System.out.print("Enter First Name: ");
                            String firstName = sc.next();

                            System.out.print("Enter Last Name: ");
                            String lastName = sc.next();

                            Student student = new Student(firstName, lastName);
                            session.persist(student);

                            tx.commit();

                            System.out.println("Student inserted successfully!");
                            break;

                        case 2:
                            System.out.print("Enter RollNo to read: ");
                            int readId = sc.nextInt();

                            Student readStudent = session.get(Student.class, readId);

                            if (readStudent != null) {
                                System.out.println(readStudent);
                            } else {
                                System.out.println("Student not found!");
                            }
                            break;

                        case 3:
                            tx = session.beginTransaction();

                            System.out.print("Enter RollNo to update: ");
                            int updateId = sc.nextInt();

                            Student updateStudent = session.get(Student.class, updateId);

                            if (updateStudent != null) {

                                System.out.print("Enter New First Name: ");
                                updateStudent.setFirstName(sc.next());

                                System.out.print("Enter New Last Name: ");
                                updateStudent.setLastName(sc.next());

                                tx.commit();
                                System.out.println("Student updated successfully!");

                            } else {
                                tx.rollback();
                                System.out.println("Student not found!");
                            }
                            break;

                        case 4:
                            tx = session.beginTransaction();

                            System.out.print("Enter RollNo to delete: ");
                            int deleteId = sc.nextInt();

                            Student deleteStudent = session.get(Student.class, deleteId);

                            if (deleteStudent != null) {

                                session.remove(deleteStudent);
                                tx.commit();

                                System.out.println("Student deleted successfully!");

                            } else {
                                tx.rollback();
                                System.out.println("Student not found!");
                            }
                            break;

                        case 5:
                            List<Student> students = session
                                    .createQuery("FROM Student", Student.class)
                                    .list();

                            System.out.println("\nAll Student Records:");

                            for (Student s : students) {
                                System.out.println(s);
                            }

                            if (students.isEmpty()) {
                                System.out.println("No student records found!");
                            }
                            break;

                        case 6:
                            running = false;
                            System.out.println("Exiting application...");
                            break;

                        default:
                            System.out.println("Invalid choice!");
                    }

                } catch (Exception e) {

                    if (tx != null && tx.isActive()) {
                        tx.rollback();
                    }

                    e.printStackTrace();
                }
            }
        }

        factory.close();
        sc.close();
    }
}
