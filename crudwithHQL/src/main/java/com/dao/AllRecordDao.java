package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.entities.Hospital;

public class AllRecordDao {
	public void FetchRecord() {
		Configuration c = new Configuration();
		c.configure();
		c.addAnnotatedClass(Hospital.class);

		SessionFactory sf = c.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		String hql = "from Hospital";
		Query<Hospital> query = ss.createQuery(hql, Hospital.class);
		List<Hospital> list = query.list();

		for (Hospital hospital : list) {
			System.out.println(hospital);
		}
		
		tr.commit();
		
		ss.close();
	}
}
