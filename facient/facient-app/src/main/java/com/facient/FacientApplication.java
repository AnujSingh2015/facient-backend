package com.facient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication(scanBasePackages = "com.facient")
@EntityScan(basePackages = "com.facient")
public class FacientApplication {

	public static void main(String[] args) {
        SpringApplication.run(FacientApplication.class, args);
	}

}
