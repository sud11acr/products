package com.project.bank.product.dao.impl;

import static io.reactivex.schedulers.Schedulers.io;

import com.project.bank.product.dao.ProductDao;
import com.project.bank.product.domain.entity.Product;
import com.project.bank.product.repository.ProductRepository;
import io.reactivex.Completable;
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

    @Override
    public Observable<Product> getProductById(String id) {
        return RxJava2Adapter.monoToSingle(repository.findById(id))
                .toObservable()
                .onErrorResumeNext(throwable -> {
                    log.warn("Product not found with id: {}", id);
                    return Observable.empty();
                })
                .subscribeOn(io())
                .doOnSubscribe(disposable -> log.info("Fetching product with id: {}", id));
    }

    @Override
    public Completable saveProduct(Product product) {
        return RxJava2Adapter.monoToCompletable(repository.save(product))
                .subscribeOn(io())
                .doOnComplete(() -> log.info("Product saved successfully: {}", product))
                .doOnError(error -> log.error("Error saving product: {}", product, error));
    }
}
