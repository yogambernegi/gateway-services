// package com.example.eureka_service;
package com.example.eureka_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EukaServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EukaServiceApplication.class, args);
	}

}
