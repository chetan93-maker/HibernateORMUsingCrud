package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entities.Student;

public class StudentDao {

	public void insertData(){
		Configuration c = new Configuration();
		c.configure();
		c.addAnnotatedClass(Student.class);
		
		SessionFactory sf = c.buildSessionFactory();
	    Session ss = sf.openSession();
	    Transaction tr = ss.beginTransaction();
	    
	    Student s = new Student();
	    s.setAge(23);
	    s.setCity("solapur");
	    s.setSname("Vikram");
	    
	    ss.persist(s);
	    
	    tr.commit();
	    
	    ss.close();
	    
	    System.out.println("Data is Inserted.......");
	}
	
}
