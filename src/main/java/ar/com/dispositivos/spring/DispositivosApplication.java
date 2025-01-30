package ar.com.dispositivos.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
//ver solo con ar.com.algtech.domain
@ComponentScan(basePackages="ar.com.dispositivos")
public class DispositivosApplication {

	public static void main(String[] args) {
		SpringApplication.run(DispositivosApplication.class, args);
	}
}
