package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entities.Hospital;

import jakarta.persistence.Query;

public class GetSingleRDao {
     public void GetSingleRec() {
    	 Configuration cf = new Configuration();
    	 cf.configure();
    	 cf.addAnnotatedClass(Hospital.class);
    	 
    	 SessionFactory sf = cf.buildSessionFactory();
    	 Session ss = sf.openSession();
    	 Transaction tr = ss.beginTransaction();
    	 
    	 int id = 1;
    	 String hql = "from Hospital where id = :id";
    	
    	 //using hibernate pkg
//    	Query<Hospital> Query = ss.createQuery(hql, Hospital.class);
//    	Query.setParameter("id", id);
//    	Hospital h = Query.uniqueResult();
        
    	 //using jakarta pkg
    	Query query = ss.createQuery(hql, Hospital.class);
    	query.setParameter("id", id);
    	Hospital h = (Hospital) query.getSingleResult();
    	 
    	System.out.println(h);
    	
    	tr.commit();
    	ss.close();
    	
     }
}
