package com.service;

import com.dao.StudentDao;

public class StudentService {

	public void inertData() {
        StudentDao sd = new StudentDao();
		sd.insertData();
		
	}

}
