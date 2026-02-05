package com.project.bank.product.dao;

import com.project.bank.product.domain.entity.Product;
import io.reactivex.Completable;
import io.reactivex.Observable;

public interface ProductDao {
    Observable<Product> create(Product product);
    Observable<Product> getProductById(String id);
    Completable saveProduct(Product product);

}
