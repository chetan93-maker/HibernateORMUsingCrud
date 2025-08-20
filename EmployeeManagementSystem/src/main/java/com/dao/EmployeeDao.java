package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entities.Employee;

public class EmployeeDao {
   public void InserData() {
	   Configuration c = new Configuration();
	   c.configure();
	   c.addAnnotatedClass(Employee.class);
	   
	   SessionFactory sf= c.buildSessionFactory();
	   Session ss = sf.openSession();
	   Transaction tr = ss.beginTransaction();
	   
	   Employee e = new Employee();
	   
	   e.setEmpName("chaitany");
	   e.setPosition("java developer");
	   e.setDepartment("java development");
	   e.setExperiance(7);
	   
	   ss.persist(e);
	   
	   tr.commit();
	   
	   ss.close();
	   
	   System.out.println("Data inserted succesfully........");	   
   }
}
