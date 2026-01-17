package com.project.bank.product.mapper;

import com.project.bank.product.domain.entity.Product;
import com.project.bank.product.domain.request.ProductRequest;
import com.project.bank.product.domain.response.ProductResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    Product buildProductEntityFromProductRequest(ProductRequest productRequest);
    ProductResponse buildProductResponseFromProductEntity(Product product);
}
