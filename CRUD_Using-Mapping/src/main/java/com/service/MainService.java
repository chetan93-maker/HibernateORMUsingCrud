package com.service;

import com.dao.MainDao;

public class MainService {
	public void insertData() {
		MainDao md = new MainDao();
		md.InserData();
	}
}
