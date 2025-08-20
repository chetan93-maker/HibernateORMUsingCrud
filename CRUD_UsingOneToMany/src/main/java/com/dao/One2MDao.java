package com.dao;

import java.util.ArrayList;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.CarCompany;
import com.entity.Cars;

public class One2MDao {
  public void one2M() {
	  Configuration cfg = new Configuration();
	  cfg.configure();
	  cfg.addAnnotatedClass(CarCompany.class);
	  cfg.addAnnotatedClass(Cars.class);
	  
	  SessionFactory sf = cfg.buildSessionFactory();
	  Session ss = sf.openSession();
	  Transaction tr = ss.beginTransaction();
	  
	  CarCompany cc = new CarCompany();
	  cc.setCC_id(1001);
	  cc.setCC_name("Tata");
	  
	  Cars cr1 = new Cars();
	  cr1.setCar_id(1121);
	  cr1.setCar_name("Punch");
	  cr1.setCar_model("2025");
	  cr1.setCc(cc);
	  
	  Cars cr2 = new Cars();
	  cr2.setCar_id(1122);
	  cr2.setCar_name("Nexon");
	  cr2.setCar_model("2022");
	  cr2.setCc(cc);
	  
	  ArrayList list = new ArrayList();
	  list.add(cr1);
	  list.add(cr2);
	  
	  ss.persist(cc);
	  ss.persist(cr1);
	  ss.persist(cr2);
	  cc.setCar(list);
	 
	  
	  tr.commit();
	  ss.close();
	  
	  System.out.println("Data is inserted......");
  }
}
