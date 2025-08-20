package com.service;

import com.dao.EmpDao;

public class EmpService {
	
	public void InserData() {
		EmpDao e = new EmpDao();
		e.InsertData();
	}

}
