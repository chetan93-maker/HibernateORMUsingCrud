package com.service;

import com.dao.EmployeeDao;

public class EmpService {

	public void InsertData() {
		EmployeeDao ed = new EmployeeDao();
		ed.InserData();
	}

}
