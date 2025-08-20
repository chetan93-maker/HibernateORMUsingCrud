package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entities.User;

public class EmpDao {
    public void InsertData() {
    	Configuration c = new Configuration();
    	c.configure();
    	c.addAnnotatedClass(User.class);
    	
    	SessionFactory sf = c.buildSessionFactory();
        Session ss = sf.openSession();
        Transaction tr  = ss.beginTransaction();
    
        User u = new User();
        u.setUsername("rohan");
        u.setPass(2542);
        
        ss.persist(u);
        
        tr.commit();
        
        ss.close();
        
        System.out.println("Data inserted succesfully.......");
    
    
    }
}
