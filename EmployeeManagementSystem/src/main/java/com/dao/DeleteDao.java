package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entities.Employee;

public class DeleteDao {
     public void DeleteDao1() {
    	 Configuration cg = new Configuration();
    	 cg.configure();
    	 cg.addAnnotatedClass(Employee.class);
    	 
    	 SessionFactory sf = cg.buildSessionFactory();
         Session ss = sf.openSession();
         Transaction tr = ss.beginTransaction();
         
         int id = 1;
         
         Employee e = ss.get(Employee.class, id);
         ss.remove(e);
         tr.commit();
         ss.close();
         
         System.out.println("Data Deleted Succesfully......");
     }
}
