package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;
import com.entities.Hospital;

public class DeleteDao {
    public void DeleteData() {
    	Configuration c = new Configuration();
    	c.configure();
    	c.addAnnotatedClass(Hospital.class);
    	
    	SessionFactory sf = c.buildSessionFactory();
        Session ss = sf.openSession();
        Transaction tr = ss.beginTransaction();
        
        int id = 1;
        String hql = "delete from Hospital where id=:id";
        MutationQuery  query=ss.createMutationQuery(hql);
        query.setParameter("id", id);
        query.executeUpdate();
       
        tr.commit();
        
        ss.close();
        
        System.out.println("Data Is Deleted.......");
    }
}
