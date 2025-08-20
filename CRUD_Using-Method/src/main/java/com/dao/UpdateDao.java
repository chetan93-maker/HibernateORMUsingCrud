package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.YogaTeacher;

public class UpdateDao {
   public void upddt() {
	   Configuration cfg = new Configuration();
	   cfg.configure();
	   cfg.addAnnotatedClass(YogaTeacher.class);
	   
	   SessionFactory sf = cfg.buildSessionFactory();
	   Session ss = sf.openSession();
	   Transaction tr = ss.beginTransaction();
	   
	   int id = 2;
	   
	   YogaTeacher yt = ss.get(YogaTeacher.class, id);
	   
	   yt.setY_name("chetan");
	   yt.setY_experiance("45");
	   
	   ss.merge(yt);
	   tr.commit();
	   ss.close();
	   
	   System.out.println("Data Updated sucessfully....");
   }
}
