package com.freebird.my_server_connect.service.impl;

import org.springframework.stereotype.Service;

import com.freebird.my_server_connect.service.interfaces.AddService;
@Service
public class AddServiceImpl implements AddService {

	@Override
	public int add(int val1, int val2) {
		// TODO Auto-generated method stub
		
		int result = val1 + val2;
		
		return result;
	}

}
