package com.inco;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.arq.inco.core.ArqIncoConfig;
import com.arq.inco.security.SecurityConfig;

@SpringBootApplication
@EnableTransactionManagement
@Configuration
@Import({ SecurityConfig.class, ArqIncoConfig.class })
public class MsUsuarioApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsUsuarioApplication.class, args);
	}

}
