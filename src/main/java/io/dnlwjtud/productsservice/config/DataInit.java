package io.dnlwjtud.productsservice.config;

import io.dnlwjtud.productsservice.dao.ProductJpaRepository;
import io.dnlwjtud.productsservice.dto.ProductRequest;
import io.dnlwjtud.productsservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.stream.IntStream;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInit implements ApplicationRunner {

    private final ProductService service;

    @Override
    public void run(ApplicationArguments args) {

        IntStream.rangeClosed(1, 20).forEach(
                i -> {
                    ProductRequest request = new ProductRequest("name%d".formatted(i), "description%d".formatted(i), i * 1000L);
                    service.save(request);
                }
        );

    }

}
