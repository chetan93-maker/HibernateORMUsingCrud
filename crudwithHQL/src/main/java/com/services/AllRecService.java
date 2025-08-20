package com.services;

import com.dao.AllRecordDao;

public class AllRecService {
    public void FetchData() {
    	AllRecordDao ad = new AllRecordDao();
        ad.FetchRecord();
        
    }
}
