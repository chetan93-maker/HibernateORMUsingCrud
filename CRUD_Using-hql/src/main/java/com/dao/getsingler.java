package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.entity.Employee;

public class getsingler {
    public void getsing() {
    	Configuration cfg = new Configuration();
    	cfg.configure();
    	cfg.addAnnotatedClass(Employee.class);
    	
    	SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();
        Transaction tr = ss.beginTransaction();
        
        int id = 1;
        String hql = "from Employee where id = :id";
        
        Query<Employee> query = ss.createQuery(hql, Employee.class);
        query.setParameter("id", id);
        Employee e = (Employee) query.getSingleResult();
        
        System.out.println(e);
    
    }
}
