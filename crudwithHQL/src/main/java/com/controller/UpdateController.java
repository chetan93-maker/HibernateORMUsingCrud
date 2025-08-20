package com.controller;

import com.services.UpdateService;

public class UpdateController {
	public static void main(String[] args) {
		UpdateService us = new UpdateService();
        us.updateData();
	}
}
