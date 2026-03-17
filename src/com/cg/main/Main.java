package com.cg.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cg.beans.Student;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String config_file_loc="/com/cg/resources/applicationContext.xml";
		ApplicationContext context=new ClassPathXmlApplicationContext(config_file_loc);
	    Student s=(Student) context.getBean("stdId");
		s.display();

	}

}
