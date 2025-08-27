package com.exemple.customer.web;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exemple.customer.config.globalconfig;

@RestController
@RefreshScope
public class configtestController {

	@Autowired 
	private globalconfig globalconfig ;
	@GetMapping("/testconfig")
	public globalconfig  configtest(){
		return  globalconfig ;
	}

}
