package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entities.Student;

public class StudentDaoUpdate {
   public void UpdateData() {
	   Configuration c = new Configuration();
	   c.configure();
	   c.addAnnotatedClass(Student.class);
	   
	   SessionFactory sf = c.buildSessionFactory();
       Session ss = sf.openSession();   
       Transaction tr = ss.beginTransaction();
       
       int id = 1;
       
       Student s1 = ss.get(Student.class, id);
       s1.setAge(45);
       s1.setCity("sangola");
       s1.setSname("balasaheb");
       
       ss.merge(s1);
       tr.commit();
       ss.close();
       
       System.out.println("Data updated succesfully.......");
   }
	
}
