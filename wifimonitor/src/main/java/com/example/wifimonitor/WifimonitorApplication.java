package com.example.wifimonitor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

import lombok.extern.slf4j.Slf4j;

@SpringBootApplication
@Slf4j
@EnableScheduling
public class WifimonitorApplication {

	public static void main(String[] args) {
		SpringApplication.run(WifimonitorApplication.class, args);
		log.info("Wifi-monitor application started");
	}

}
