package com.kashly;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(exclude = {
		org.springframework.ai.vectorstore.mongodb.autoconfigure.MongoDBAtlasVectorStoreAutoConfiguration.class })
public class KashlyApplication {

	public static void main(String[] args) {
		SpringApplication.run(KashlyApplication.class, args);
	}

}
