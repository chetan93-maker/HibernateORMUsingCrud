package com.dao;


import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.entities.Student;

public class FetchDao {
   public void FetchData() {
	   Configuration cf = new Configuration();
       cf.configure();
       cf.addAnnotatedClass(Student.class);
       
       SessionFactory sf = cf.buildSessionFactory();
       Session ss = sf.openSession();
       ss.beginTransaction();
       
       String hql = "from Student";
       Query<Student> qr = ss.createQuery(hql, Student.class);
       List<Student> sd =  qr.list();
       
       for (Student student : sd) {
		System.out.println(student);
	}
      
   
   }
}
