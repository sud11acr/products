package com.project.bank.product.mapper;

import com.project.bank.product.domain.entity.Product;
import com.project.bank.product.domain.request.ProductRequest;
import com.project.bank.product.domain.response.ProductResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    Product buildProductEntityFromProductRequest(ProductRequest productRequest);
    ProductResponse buildProductResponseFromProductEntity(Product product);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateProductEntityFromRequest(ProductRequest productRequest, @MappingTarget Product product);
}
