package com.FivBanking.FivBanking.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/earth")
public class BankingController 
{
	
	 
	@GetMapping("/getUser")
	public String getData()
	{
		return "Welcome to Spring";
	}
	
	
	

}
