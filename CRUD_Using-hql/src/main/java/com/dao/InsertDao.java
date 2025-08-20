package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.entity.Employee;

public class InsertDao {
    public void Insertdt() {
    	Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Employee.class);
        
        SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();
        Transaction tr = ss.beginTransaction();
        
        String hql = "Insert into Employee(name,age) values(:name, :age)";
        
        Query<Employee> qr = ss.createNativeQuery(hql);
        qr.setParameter("name", "gaurav");
        qr.setParameter("age", 22);
        qr.executeUpdate();
        
        tr.commit();
        ss.close();
        
        System.out.println("Data Inserted succesfully.....");
    }
}
