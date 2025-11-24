package io.github.arasdenizhan.httpservice.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.service.registry.ImportHttpServices;

@SpringBootApplication
public class HttpServiceDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(HttpServiceDemoApplication.class, args);
	}

}
