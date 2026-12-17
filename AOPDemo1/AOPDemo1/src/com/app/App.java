package com.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.dao.StudentDAO;
import com.app.dao.TeacherDAO;

public class App {

		public static void main(String[] args) {
			AnnotationConfigApplicationContext context = new 
					AnnotationConfigApplicationContext(AppConfig.class);
			
			StudentDAO studentDAO = context.getBean("studentDAO",StudentDAO.class);
			
			TeacherDAO teacherDAO = context.getBean("teacherDAO",TeacherDAO.class);
			
			studentDAO.addStudent();
			teacherDAO.addTeacher();
			
			
			
			
		}
}
