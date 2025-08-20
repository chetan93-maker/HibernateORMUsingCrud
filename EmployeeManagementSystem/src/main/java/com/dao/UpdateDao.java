package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entities.Employee;

public class UpdateDao {
    public void UpdateData1() {
    	Configuration cf = new Configuration();
        cf.configure();
        cf.addAnnotatedClass(Employee.class);
        
        SessionFactory sf = cf.buildSessionFactory();
        Session ss = sf.openSession();
        Transaction tr = ss.beginTransaction();
        
        int id = 2;
        
        Employee e = ss.get(Employee.class, id);
        e.setEmpName("dinesh");
        e.setPosition("tester");
        e.setDepartment("testing");
        e.setExperiance(5);
        
        ss.merge(e);
        
        tr.commit();
        
        ss.close();
        
        System.out.println("Data Updated Succesfully......");
        
    }
}
