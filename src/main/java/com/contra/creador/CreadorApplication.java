package com.contra.creador;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CreadorApplication {

	public static void main(String[] args) {
		SpringApplication.run(CreadorApplication.class, args);
	}
	
	@Bean
	public ServletRegistrationBean<MiServlet> miServletRegistration(){
		ServletRegistrationBean<MiServlet> registrationBean = new ServletRegistrationBean<>(new MiServlet(), "/xd");
		return registrationBean;
	}

}
