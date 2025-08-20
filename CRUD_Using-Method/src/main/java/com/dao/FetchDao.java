package com.dao;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.entity.YogaTeacher;

public class FetchDao {
    public void FetchDT() {
    	Configuration  cfg = new Configuration();
    	cfg.configure();
    	cfg.addAnnotatedClass(YogaTeacher.class);
    	
    	SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();
        Transaction tr = ss.beginTransaction();
        
        String hql = "from YogaTeacher";
        
        Query<YogaTeacher> qr = ss.createQuery(hql, YogaTeacher.class);
        List<YogaTeacher> lt = qr.list();
        
        for (YogaTeacher YogaTeacher : lt) {
        	System.out.println(YogaTeacher);
        }
    }
}
