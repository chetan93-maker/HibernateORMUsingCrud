package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.entities.Hospital;

public class InsertDao {
   public void InsertData() {
	   Configuration c = new Configuration();
	   c.configure();
       c.addAnnotatedClass(Hospital.class);
       
       SessionFactory sf = c.buildSessionFactory();
       Session ss = sf.openSession();  
       Transaction tr = ss.beginTransaction();
       
       String hql = "Insert into Hospital(patname, patage, PatDisease, patSection) values (:patname, :patage, :PatDisease, :patSection)";
       
       Query<Hospital> qr = ss.createNativeQuery(hql);
       qr.setParameter("patname", "gaurav");
       qr.setParameter("patage", 22);
       qr.setParameter("PatDisease", "covid");
       qr.setParameter("patSection", "Normal");
       qr.executeUpdate();
       
       System.out.println("Data Insereted Succesfully......");
       
       tr.commit();
       
       ss.close();
   }
}
