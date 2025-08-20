package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

import com.entity.Employee;

public class deletedao {
	public void deldt() {
		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Employee.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
	    Transaction tr = ss.beginTransaction();
	
	    int id = 2;
	    
	    String hql = "delete from Employee where id = :id";
        MutationQuery mq =  ss.createMutationQuery(hql);
        mq.setParameter("id", id);
        mq.executeUpdate();
        
        tr.commit();
        
        ss.close();
	    
	
	
	}
}
