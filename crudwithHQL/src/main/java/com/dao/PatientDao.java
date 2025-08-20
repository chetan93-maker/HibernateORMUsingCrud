package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.entities.Hospital;


public class PatientDao {
	
	public void FetchData() {
		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Hospital.class);
		
		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();
		
		String hql = "from Hospital";
		Query<Hospital> Query = ss.createQuery(hql, Hospital.class);
		List<Hospital> list = Query.list();
		
		for (Hospital hs : list) {
			System.out.println(hs);
		}
		
	}

}
