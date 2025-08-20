package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.YogaTeacher;

public class DeleteDao {
     public void Deldt() {
    	 Configuration cfg = new Configuration();
    	 cfg.configure();
    	 cfg.addAnnotatedClass(YogaTeacher.class);
    	 
    	 SessionFactory sf = cfg.buildSessionFactory();
    	 Session ss = sf.openSession();
    	 Transaction tr = ss.beginTransaction();
    	 
    	 int id = 2;
    	 
    	 YogaTeacher yt = ss.get(YogaTeacher.class, id);
    	 
    	 ss.remove(yt);
    	 
    	 tr.commit();
    	 
    	 ss.close();
    	 
    	 System.out.println("Data Deleted Succesfully.......");
     }
}
