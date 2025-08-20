package com.controller;

import com.services.AllRecService;

public class AllRecController {
	public static void main(String[] args) {

		AllRecService as = new AllRecService();
		as.FetchData();

	}

}