package com.freebird.my_server_connect.controller;

import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.freebird.my_server_connect.service.impl.AddServiceImpl;
import com.freebird.my_server_connect.service.impl.DivServiceImpl;
import com.freebird.my_server_connect.service.impl.MulServiceImpl;
import com.freebird.my_server_connect.service.impl.SubServiceImpl;
import com.freebird.my_server_connect.service.interfaces.AddService;
import com.freebird.my_server_connect.service.interfaces.DivService;
import com.freebird.my_server_connect.service.interfaces.MulService;
import com.freebird.my_server_connect.service.interfaces.SubService;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequiredArgsConstructor
public class MathController {
	
	private final AddService addService;
	
	private final ApplicationContext applicationContext;
	
	
	// create a method init() with @PostConstruct annotation and use applicationcontext to print all beans names in applicationcontext container
	@PostConstruct
	public void init() {
				log.info("MathController.init() called", applicationContext);
		log.info("MathController.init() printing all bean names in application context:");
		// Get the application context and print all bean names
		String[] beanNames = applicationContext.getBeanDefinitionNames();
		for (String beanName : beanNames) {
			log.info("Bean name: {}", beanName);
		}
	}
	
    @GetMapping("/add")
    public int getAdd(@RequestParam int val1, @RequestParam int val2) {
//    	log.info("Hello");
        log.info("MathController.getAdd() called with val1 = {} and val2 = {}", val1, val2);
        AddService addService = new AddServiceImpl();
        log.info("MathController.getAdd() calling addService.add() with val1 = {} and val2 = {}", val1, val2);
        int result = addService.add(val1, val2);
        log.info("MathController.getAdd() returning result = {}", result);
        return result;
    }

    @GetMapping("/subtract")
    public int getSubtract(@RequestParam int val1, @RequestParam int val2) {
        log.info("MathController.getSubtract() called with val1 = {} and val2 = {}", val1, val2);
        SubService subService = new SubServiceImpl();
        log.info("MathController.getSubtract() calling subService.subtract() with val1 = {} and val2 = {}", val1, val2);
        int result = subService.subtract(val1, val2);
        log.info("MathController.getSubtract() returning result = {}", result);
        return result;
    }

    @GetMapping("/multiply")
    public int getMultiply(@RequestParam int val1, @RequestParam int val2) {
        log.info("MathController.getMultiply() called with val1 = {} and val2 = {}", val1, val2);
        MulService mulService = new MulServiceImpl();
        log.info("MathController.getMultiply() calling mulService.multiply() with val1 = {} and val2 = {}", val1, val2);
        int result = mulService.multiply(val1, val2);
        log.info("MathController.getMultiply() returning result = {}", result);
        return result;
    }

    @GetMapping("/divide")
    public int getDivide(@RequestParam int val1, @RequestParam int val2) {
        log.info("MathController.getDivide() called with val1 = {} and val2 = {}", val1, val2);
        DivService divService = new DivServiceImpl();
        log.info("MathController.getDivide() calling divService.divide() with val1 = {} and val2 = {}", val1, val2);
        int result = divService.divide(val1, val2);
        log.info("MathController.getDivide() returning result = {}", result);
        return result;
    }
}
