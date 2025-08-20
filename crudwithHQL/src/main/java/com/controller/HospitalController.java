package com.controller;

import com.services.HospitalServices;

public class HospitalController {
	public static void main(String[] args) {

		HospitalServices hs = new HospitalServices();
		
		hs.FetchData();
	}
}