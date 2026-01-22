package com.RPG.RPGCharacher;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RpgCharacherBuilderApplication {

	public static void main(String[] args) {

		io.github.cdimascio.dotenv.Dotenv // Load .env file
                .configure()
                .ignoreIfMissing()
                .load();

		SpringApplication.run(RpgCharacherBuilderApplication.class, args);
	}

}
