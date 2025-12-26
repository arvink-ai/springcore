package io.github.arvin.skeleton;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

@SpringBootApplication
public class SkeletonApplication {

	public static void main(String[] args) {
		SpringApplication.run(SkeletonApplication.class, args);
	}

	@Bean
	public CommandLineRunner showMappings(RequestMappingHandlerMapping mapping) {
		return args -> {
			System.out.println("=== Registered request mappings ===");
			mapping.getHandlerMethods().forEach((info, method) -> {
				System.out.println(info + " -> " + method.getMethod().getDeclaringClass().getSimpleName() + "." + method.getMethod().getName());
			});
		};
	}

}
