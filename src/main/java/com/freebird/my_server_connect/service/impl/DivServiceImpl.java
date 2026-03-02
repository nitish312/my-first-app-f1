package com.freebird.my_server_connect.service.impl;

import org.springframework.stereotype.Service;

import com.freebird.my_server_connect.service.interfaces.DivService;
@Service
public class DivServiceImpl implements DivService {

	@Override
	public int divide(int val1, int val2) {
		if (val2 == 0) {
			return 0;
		}
		return val1 / val2;
	}

}
