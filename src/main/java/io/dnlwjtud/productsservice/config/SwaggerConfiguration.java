package io.dnlwjtud.productsservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfiguration {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(
                    new Info()
                        .title("상품 API")
                        .description("상품을 추가하기 위한 API의 문서입니다.")
                        .version("0.0.1")
                );
    }

}
