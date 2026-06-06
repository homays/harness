package com.huron.harness;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.huron.harness.mapper")
public class HarnessApplication {

	public static void main(String[] args) {
		SpringApplication.run(HarnessApplication.class, args);
	}

}
