package com.nunegal.prueba.rafael.yebenes.services;

import com.nunegal.prueba.rafael.yebenes.model.Product;
import com.nunegal.prueba.rafael.yebenes.util.constants;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@Configuration
@ConfigurationProperties(prefix = "api.product")
@Data
public class ProductService {

    private final RestTemplate restTemplate;

    private String baseUrl;

    public ProductService(RestTemplateBuilder restTemplateBuilder) {
        this.restTemplate = restTemplateBuilder.build();
    }

    public List<Optional<Product>> getProductSimilarities(Integer productId){

        return getSimilarProductIds(productId).stream()
                .map(this::getProductById)
                .collect(Collectors.toList());
    }


    public List<Integer> getSimilarProductIds(Integer productId) {

        return Arrays.asList(Objects.requireNonNull(restTemplate.getForObject(baseUrl + constants.SIMILARS_URL, Integer[].class, productId)));
    }

    @CircuitBreaker(name = "productService", fallbackMethod = "fallbackGetProduct")
    @Retry(name = "productService")
    @TimeLimiter(name = "productService")
    public Optional<Product> getProductById(Integer productId) {

        try{
            Product p =  restTemplate.getForObject(baseUrl + constants.PRODUCT_URL, Product.class, productId);
            return Optional.ofNullable(p);

        }catch (HttpClientErrorException e){
            log.warn("Product {} not found: {}", productId, e.getStatusCode());
            return Optional.empty();

        }catch (HttpServerErrorException e) {
            log.error("Server error for product {}: {}", productId, e.getStatusCode());
            return Optional.empty();
    }
    }
}
