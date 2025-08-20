package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entities.User;

public class DeleteDao {

	public void DeleteData() {
      Configuration c = new Configuration();
      c.configure();
      c.addAnnotatedClass(User.class);
      
      
      SessionFactory sf = c.buildSessionFactory();
      Session ss = sf.openSession();
      Transaction tr = ss.beginTransaction();
      
      int id = 2;
      
      User u = ss.get(User.class, id);
      
      ss.remove(u);
      
      tr.commit();
      
      ss.close();
	}

}
