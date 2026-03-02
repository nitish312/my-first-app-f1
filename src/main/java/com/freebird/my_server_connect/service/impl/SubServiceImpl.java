package com.freebird.my_server_connect.service.impl;

import org.springframework.stereotype.Service;

import com.freebird.my_server_connect.service.interfaces.SubService;

@Service
public class SubServiceImpl implements SubService {

	@Override
	public int subtract(int val1, int val2) {
		return val1 - val2;
	}

}