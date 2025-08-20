package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.YogaTeacher;

public class InsertData {

	public void insertd() {
		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(YogaTeacher.class);
		
		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();
		
		YogaTeacher yt = new YogaTeacher();
		yt.setY_name("gaurav");
		yt.setY_experiance("12 years");
		
		ss.persist(yt);
		tr.commit();
		ss.close();
		
		System.out.println("Data Inserted Sucessfully......");
	}
}
