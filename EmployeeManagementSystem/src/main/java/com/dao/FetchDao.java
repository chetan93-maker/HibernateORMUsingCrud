package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.entities.Employee;

public class FetchDao {
    public void FetchData() {
    	Configuration cf = new Configuration();
    	cf.configure();
    	cf.addAnnotatedClass(Employee.class);
    	
    	SessionFactory sf = cf.buildSessionFactory();
    	Session ss = sf.openSession();
    	Transaction tr = ss.beginTransaction();
    	
    	String hqlqr = "from Employee";
    	Query<Employee> query = ss.createQuery(hqlqr, Employee.class);
        List<Employee> list = query.list();
        
        for (Employee employee : list) {
			System.out.println(employee);
		}
    }
}
