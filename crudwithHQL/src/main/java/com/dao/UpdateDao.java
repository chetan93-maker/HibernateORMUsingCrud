package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;

import com.entities.Hospital;

public class UpdateDao {
	public void UpdateData() {
        Configuration c = new Configuration();
        c.configure();
        c.addAnnotatedClass(Hospital.class);
        
        SessionFactory sf = c.buildSessionFactory();
        Session ss = sf.openSession();
        Transaction tr = ss.beginTransaction();
        
      
        int patientID = 2;
        
        String hql = "update Hospital set patname=:patname, patage=:patage, PatDisease=:PatDisease, patSection=:patSection where patientID =:patientID ";
        MutationQuery query = ss.createMutationQuery(hql);
	    query.setParameter("patname", "Chetan");
	    query.setParameter("patage", 21);
	    query.setParameter("PatDisease", "fattylever");
	    query.setParameter("patSection", "normal");
	    query.setParameter("patientID", 2);
	    query.executeUpdate();
	    
	    tr.commit();
	    ss.close();
	    
	    System.out.println("Record updated successfully.......");
	    
	}
}
