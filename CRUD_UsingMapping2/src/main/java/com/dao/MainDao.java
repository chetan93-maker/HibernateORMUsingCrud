package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Home;
import com.entity.Owner;

public class MainDao {
   public void InsertData() {
	   Configuration cf = new Configuration();
       cf.configure();
       cf.addAnnotatedClass(Home.class);
       cf.addAnnotatedClass(Owner.class);
       
       SessionFactory sf = cf.buildSessionFactory();
       Session ss = sf.openSession();
       Transaction tr = ss.beginTransaction();
       
       Home h = new Home();
       h.setH_id(101);
       h.setH_type("Farmhouse");
       
       ss.persist(h);
       
       Owner o = new Owner();
       o.setOw_name("chetan");
       o.setOw_city("pune");
       o.setOw_phone("9359408267");
       o.setH(h);
       
       ss.persist(o);
       
       System.out.println("Data inserted succesfully.......");
       
       tr.commit();
       
       ss.close();
   }
}
