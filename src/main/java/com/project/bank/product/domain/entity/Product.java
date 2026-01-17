package com.project.bank.product.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "products")
public class Product {
    @Id
    private String id;
    private String idCustomer;
    private String description;
    private String productType;
    private BigDecimal maintenanceCost;
    private BigDecimal interestRate;
    private BigDecimal maximumLimitCredit;
    private LocalDate dayFixedTerm;
    private int maximumMovements;
    private BigDecimal balance;
    private BigDecimal commission;
    private boolean status;
    private LocalDate creationDate;
    private LocalDate modificationDate;


}
