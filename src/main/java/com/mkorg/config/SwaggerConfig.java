package com.mkorg.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
//@EnableSwagger2 old code for java-11 spring 3.00
public class SwaggerConfig {
//@Bean
//	public Docket restApi() {
//		return new Docket(DocumentationType.SWAGGER_2)
//				.select()
//				.apis(RequestHandlerSelectors.basePackage("com.mkorg.controller"))
//				.paths(PathSelectors.any())
//              .build();
//		
//	}
//NEW for java 17
	@Bean
	public OpenAPI customOpenAPI() {
		return new OpenAPI().info(new Info().title("STOCK_PRICE_CALC API").version("1.0.0")
				.description("API documentation for MKOrg controllers_rest"));
	}
	//JSON: http://localhost:8081/v3/api-docs
	// UI-Swagger   : http://localhost:8081/swagger-ui/index.html
	//http://localhost:2222/swagger-ui/index.html
}
