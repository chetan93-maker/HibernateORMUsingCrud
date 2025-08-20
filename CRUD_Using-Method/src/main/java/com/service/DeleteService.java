package com.service;

import com.dao.DeleteDao;

public class DeleteService {
   public void DeleteData() {
	   DeleteDao dd = new DeleteDao();
	   dd.Deldt();
   }
}
