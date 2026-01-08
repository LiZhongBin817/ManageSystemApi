package com.manage.framework.config;

import java.util.Arrays;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;

@Slf4j // 加日志注解
@Configuration
public class SpringDocConfig {

        @PostConstruct
        public void init() {
                log.info("===== SpringDocConfig 配置类已加载 =====");
        }

        @Bean
        public OpenAPI customOpenAPI() {
                return new OpenAPI()
                                .openapi("3.0.0")
                                .info(new Info()
                                                .title("API文档")
                                                .description("应用接口文档")
                                                .version("1.0.0"))
                                .components(new Components()
                                                .addSecuritySchemes("Bearer", new SecurityScheme()
                                                                .type(SecurityScheme.Type.HTTP)
                                                                .scheme("bearer")
                                                                .bearerFormat("JWT")))
                                .security(Arrays.asList(new SecurityRequirement().addList("Bearer")))
                                .externalDocs(new ExternalDocumentation()
                                                .description("更多文档")
                                                .url("https://springdoc.org"));

        }
}
