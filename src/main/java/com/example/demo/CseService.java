package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class CseService {
	 public String createGreeting(String name) {
	        return "WELCOME, " + name + "from final year cse!";
	    }

}
