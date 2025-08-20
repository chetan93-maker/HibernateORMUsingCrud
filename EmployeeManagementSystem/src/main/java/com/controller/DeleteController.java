package com.controller;

import com.service.DeleteService;

public class DeleteController {
	public static void main(String[] args) {
    DeleteService ds = new DeleteService();
	ds.DeleteData();
	}
}
