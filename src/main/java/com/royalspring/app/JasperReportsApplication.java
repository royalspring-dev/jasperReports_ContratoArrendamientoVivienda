package com.royalspring.app;

import com.royalspring.app.util.GlobalDataUtil;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JasperReportsApplication {

	static void main(String[] args) {
		SpringApplication.run(JasperReportsApplication.class, args);

        IO.println(GlobalDataUtil.ROYAL_SPRING);
        IO.println("http://localhost:9000/rental-contracts");

	}

}
