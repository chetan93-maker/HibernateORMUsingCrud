package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.entities.User;

public class FetchDao {
	public void FetchData() {
		Configuration cf = new Configuration();
		cf.configure();
		cf.addAnnotatedClass(User.class);

		SessionFactory sf = cf.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		String hqlQuery = "from User";
		Query<User> query = ss.createQuery(hqlQuery, User.class);
		List<User> list = query.list();

		for (User user : list) {
			System.out.println(user);
		}
	}
}
