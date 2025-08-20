package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entities.Student;

public class StudentDao1 {
	
    public void DeleteData() {
    	Configuration c = new Configuration();
    	c.configure();
    	c.addAnnotatedClass(Student.class);
        
    	SessionFactory sf = c.buildSessionFactory();
    	Session ss = sf.openSession();
        Transaction tr = ss.beginTransaction();
        
        int id = 4;
        
        Student s1 = ss.get(Student.class, id);
        ss.remove(s1);
        
        tr.commit();
        
        ss.close();
        
        System.out.println("Data Deleted Succesfully......");
        
    }
}
