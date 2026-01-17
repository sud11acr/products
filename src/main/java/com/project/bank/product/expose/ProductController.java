package com.project.bank.product.expose;

import com.project.bank.product.domain.request.ProductRequest;
import com.project.bank.product.domain.response.ProductResponse;
import com.project.bank.product.service.ProductService;
import io.reactivex.Maybe;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("v1/api/products")
public class ProductController {
    private final ProductService productService;

    @PostMapping
    public Maybe<ResponseEntity<ProductResponse>> createProduct(@RequestBody ProductRequest productRequest) {
        log.info("Begin createProduct - ProductController");
        return productService.createProduct(productRequest)
                .map(response -> ResponseEntity.created(URI.create("")).body(response))
                .firstElement()
                .doOnSuccess(success ->
                        log.info("End createProduct - ProductController"))
                .doOnError(error ->
                        log.error("Error in createProduct - {}", error.getMessage(), error));
    }
}
