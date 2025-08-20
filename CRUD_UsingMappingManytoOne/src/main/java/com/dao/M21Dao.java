package com.dao;

import java.util.ArrayList;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Department;
import com.entity.Employee;

public class M21Dao {
 
	public void M21() {
		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Department.class);
		cfg.addAnnotatedClass(Employee.class);
		
		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();
		
		Department d = new Department();
		d.setDept_id(101);
		d.setDept_name("management");
		
		Employee e1 = new Employee();
		e1.setEmp_id(1);
		e1.setEmp_name("chetan");
		e1.setEmp_position("java developer");
		e1.setEmp_salary("12lpa");
		e1.setDept(d);
		
		Employee e2 = new Employee();
		e2.setEmp_id(2);
		e2.setEmp_name("rahul");
		e2.setEmp_position("react developer");
		e2.setEmp_salary("5lpa");
		e2.setDept(d);
		
		ArrayList list = new ArrayList();
		list.add(e1);
		list.add(e2);
	
		ss.persist(d);
		ss.persist(e1);
		ss.persist(e2);
		d.setEmp(list);
		
		System.out.println("Data is inserted....");
		tr.commit();
		ss.close();
	}
}
