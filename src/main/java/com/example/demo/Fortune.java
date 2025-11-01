package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class Fortune {
	
	@RequestMapping("/Fortune")
	
	public String start() {
		
		double num = Math.random();
		
		if(num >1.0) {
			
			return "file1";
			
		}else if(0.7 <num && num< 1.0) {
			return "file2";
			
		}else {
			return "file3";
		}
	

	}
	
	

}
