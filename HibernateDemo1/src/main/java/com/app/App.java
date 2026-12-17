
package com.app;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.app.entity.Instructor;
import com.app.entity.InstructorDetails;

public class App {

    public static void main(String[] args) {

        SessionFactory sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Instructor.class)
                .addAnnotatedClass(InstructorDetails.class)
                .buildSessionFactory();

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== HIBERNATE CRUD =====");
            System.out.println("1. CREATE");
            System.out.println("2. READ");
            System.out.println("3. UPDATE");
            System.out.println("4. DELETE");
            System.out.println("5. EXIT");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            Session session = sessionFactory.openSession();

            try {

                switch (choice) {

                    case 1:

                        System.out.print("Enter First Name: ");
                        String fname = sc.next();

                        System.out.print("Enter Last Name: ");
                        String lname = sc.next();

                        System.out.print("Enter Email: ");
                        String email = sc.next();

                        System.out.print("Enter YouTube Channel: ");
                        String channel = sc.next();

                        System.out.print("Enter Hobby: ");
                        String hobby = sc.next();

                        InstructorDetails details =
                                new InstructorDetails(channel, hobby);

                        Instructor instructor =
                                new Instructor(fname, lname, email, details);

                        session.beginTransaction();

                        session.persist(instructor);

                        session.getTransaction().commit();

                        System.out.println("Record Inserted Successfully!");

                        break;

                    case 2:

                        System.out.print("Enter Instructor ID to Read: ");
                        int readId = sc.nextInt();

                        Instructor readInstructor =
                                session.get(Instructor.class, readId);

                        if (readInstructor != null) {

                            System.out.println("\nInstructor Details");
                            System.out.println("ID: " + readInstructor.getId());
                            System.out.println("First Name: " + readInstructor.getFirstName());
                            System.out.println("Last Name: " + readInstructor.getLastName());
                            System.out.println("Email: " + readInstructor.getEmail());

                            InstructorDetails d =
                                    readInstructor.getInstructorDetails();

                            if (d != null) {
                                System.out.println("YouTube Channel: " + d.getYoutube_Channel());
                                System.out.println("Hobby: " + d.getHobby());
                            }

                        } else {

                            System.out.println("Record Not Found!");

                        }

                        break;

                    case 3:

                        System.out.print("Enter Instructor ID to Update: ");
                        int updateId = sc.nextInt();

                        session.beginTransaction();

                        Instructor updateInstructor =
                                session.get(Instructor.class, updateId);

                        if (updateInstructor != null) {

                            System.out.print("Enter New First Name: ");
                            updateInstructor.setFirstName(sc.next());

                            System.out.print("Enter New Last Name: ");
                            updateInstructor.setLastName(sc.next());

                            System.out.print("Enter New Email: ");
                            updateInstructor.setEmail(sc.next());

                            InstructorDetails updateDetails =
                                    updateInstructor.getInstructorDetails();

                            if (updateDetails != null) {

                                System.out.print("Enter New YouTube Channel: ");
                                updateDetails.setYoutube_Channel(sc.next());

                                System.out.print("Enter New Hobby: ");
                                updateDetails.setHobby(sc.next());

                            }

                            session.getTransaction().commit();

                            System.out.println("Record Updated Successfully!");

                        } else {

                            session.getTransaction().rollback();

                            System.out.println("Record Not Found!");

                        }

                        break;

                    case 4:

                        System.out.print("Enter Instructor ID to Delete: ");
                        int deleteId = sc.nextInt();

                        session.beginTransaction();

                        Instructor deleteInstructor =
                                session.get(Instructor.class, deleteId);

                        if (deleteInstructor != null) {

                            session.remove(deleteInstructor);

                            session.getTransaction().commit();

                            System.out.println("Record Deleted Successfully!");

                        } else {

                            session.getTransaction().rollback();

                            System.out.println("Record Not Found!");

                        }

                        break;

                    case 5:

                        System.out.println("Program Terminated!");

                        session.close();
                        sessionFactory.close();
                        sc.close();

                        return;

                    default:

                        System.out.println("Invalid Choice!");

                }

            } catch (Exception e) {

                if (session.getTransaction().isActive()) {
                    session.getTransaction().rollback();
                }

                System.out.println("Error: " + e.getMessage());

            } finally {

                if (session.isOpen()) {
                    session.close();
                }

            }

        }
    }
}
