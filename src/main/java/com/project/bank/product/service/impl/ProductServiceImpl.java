package com.project.bank.product.service.impl;

import com.project.bank.product.dao.ProductDao;
import com.project.bank.product.domain.request.ProductRequest;
import com.project.bank.product.domain.response.ProductResponse;
import com.project.bank.product.mapper.ProductMapper;
import com.project.bank.product.service.ProductService;
import io.reactivex.Completable;
import io.reactivex.Observable;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService {
    private final ProductDao productDao;
    private final ProductMapper productMapper;

    @Override
    public Observable<ProductResponse> createProduct(ProductRequest productRequest) {
        return productDao.create(
                productMapper.buildProductEntityFromProductRequest(productRequest))
                .map(productMapper::buildProductResponseFromProductEntity)
                .doOnNext(response ->
                        log.info("ProductResponse created successfully: {}", response))
                .doOnError(error ->
                        log.error("Error creating ProductResponse from request: {}",
                                productRequest, error));
    }

    @Override
    public Completable updatePartialProduct(ProductRequest productRequest, String id) {
        return productDao.getProductById(id)
                .flatMapCompletable(existing -> {
                    productMapper.updateProductEntityFromRequest(productRequest, existing);
                    return productDao.saveProduct(existing);
                })
                .doOnComplete(() -> log.info("ProductResponse updated successfully"))
                .doOnError(error ->
                        log.error("Error updating ProductResponse with id {}: {}", id, error.getMessage()));
    }
}
