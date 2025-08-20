package com.services;

import com.dao.UpdateDao;

public class UpdateService {
  public void updateData() {
	  UpdateDao ud = new UpdateDao();
	  ud.UpdateData();
  }
}
