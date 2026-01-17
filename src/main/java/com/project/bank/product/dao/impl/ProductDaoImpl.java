package com.project.bank.product.dao.impl;

import static io.reactivex.schedulers.Schedulers.io;

import com.project.bank.product.dao.ProductDao;
import com.project.bank.product.domain.entity.Product;
import com.project.bank.product.repository.ProductRepository;
import io.reactivex.Observable;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import reactor.adapter.rxjava.RxJava2Adapter;

@Component
@RequiredArgsConstructor
@Slf4j
public class ProductDaoImpl implements ProductDao {
    private final ProductRepository repository;

    @Override
    public Observable<Product> create(Product product) {
        return RxJava2Adapter.monoToSingle(repository.save(product))
                .subscribeOn(io())
                .toObservable()
                .doOnNext(savedProduct -> log.info("Product created successfully"))
                .doOnError(error -> log.error("Error creating product: ", error));
    }
}
