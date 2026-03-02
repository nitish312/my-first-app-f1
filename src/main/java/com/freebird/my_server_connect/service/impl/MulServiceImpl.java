package com.freebird.my_server_connect.service.impl;

import org.springframework.stereotype.Service;

import com.freebird.my_server_connect.service.interfaces.MulService;

@Service
public class MulServiceImpl implements MulService {

	@Override
	public int multiply(int val1, int val2) {
		return val1 * val2;
	}

}
