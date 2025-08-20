package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Person;
import com.entity.phone;

public class MainDao {
   public void InserData() {
	   Configuration cf = new Configuration();
       cf.configure();
       cf.addAnnotatedClass(Person.class);
       cf.addAnnotatedClass(phone.class);
       
       SessionFactory sf = cf.buildSessionFactory();
       Session ss = sf.openSession();
       Transaction tr = ss.beginTransaction();
       
       Person p = new Person();
       p.setP_id(12);
       p.setP_name("chetan");
       
       ss.persist(p);
       
       phone ph = new phone();
       ph.setPh_name("oppoA1k");
       ph.setPh_company("oppo");
       ph.setPs(p);
       
       ss.persist(ph);
       
       System.out.println("Data inserted succesfully....");
       
       tr.commit();
       
       ss.close();
   }
}
