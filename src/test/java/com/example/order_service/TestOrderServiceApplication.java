package com.example.order_service;

import org.springframework.boot.SpringApplication;
import org.springframework.cloud.stream.binder.test.TestChannelBinderConfiguration;

public class TestOrderServiceApplication {

	public static void main(String[] args) {
		SpringApplication.from(OrderServiceApplication::main)
				.with(TestcontainersConfiguration.class, TestChannelBinderConfiguration.class)
				.run(args);
	}

}
