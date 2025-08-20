package com.service;

import com.dao.UpdateDao;

public class UpdateService {
     public void UpdateData() {
    	 UpdateDao ud = new UpdateDao();
    	 ud.upddt();
     }
}
