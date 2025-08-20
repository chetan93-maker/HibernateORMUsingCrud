package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entities.User;

public class UpdateDao {
	
	public void UpdateDaoM() {
    Configuration c = new Configuration();
    c.configure();
    c.addAnnotatedClass(User.class);
    
    SessionFactory sf = c.buildSessionFactory();
    Session ss = sf.openSession();
    Transaction tr = ss.beginTransaction();
    
    int id = 1;
    
    User u = ss.get(User.class, id);
    u.setUsername("karim");
    u.setPass(32121);
    
    ss.merge(u);
    
    tr.commit();
    
    ss.close();
    
    System.out.println("Data Upadated Succesfully.......");
	}
}
