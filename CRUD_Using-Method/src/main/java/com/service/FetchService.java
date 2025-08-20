package com.service;

import com.dao.FetchDao;

public class FetchService {
    public void FetchData() {
    	FetchDao fd = new FetchDao();
    	fd.FetchDT();
    }
}
