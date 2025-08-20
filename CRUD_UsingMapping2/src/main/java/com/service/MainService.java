package com.service;

import com.dao.MainDao;

public class MainService {
   public void InsertData() {
	   MainDao md = new MainDao();
	   md.InsertData();
   }
}
