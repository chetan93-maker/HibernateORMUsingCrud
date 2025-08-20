package com.services;

import com.dao.PatientDao;

public class HospitalServices {
	public void FetchData() {
		PatientDao pd = new PatientDao();
		pd.FetchData();
	}

}
