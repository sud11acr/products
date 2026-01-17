package com.project.bank.product.service;

import com.project.bank.product.domain.request.ProductRequest;
import com.project.bank.product.domain.response.ProductResponse;
import io.reactivex.Observable;

public interface ProductService {
    Observable<ProductResponse> createProduct(ProductRequest productRequest);

}
