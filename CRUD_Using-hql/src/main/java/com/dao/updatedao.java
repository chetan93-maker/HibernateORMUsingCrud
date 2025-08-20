package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;

import com.entity.Employee;

public class updatedao {
  public void updatedt() {
	 Configuration cfg = new Configuration();
	 cfg.configure();
	 cfg.addAnnotatedClass(Employee.class);
	 
	 SessionFactory sf = cfg.buildSessionFactory();
     Session ss = sf.openSession();
     Transaction tr = ss.beginTransaction();
  
     int id = 1;
     
     String hql = "update Employee set name = :name, age = :age  where id = :id";
     MutationQuery mq = ss.createMutationQuery(hql);
     mq.setParameter("name", "rohan");
     mq.setParameter("age", 32);
     mq.executeUpdate();
     
     tr.commit();
     
     ss.close();
     
     System.out.println("Data updated succesfully......");
     
     
  }
}
