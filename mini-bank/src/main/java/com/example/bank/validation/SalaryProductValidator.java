package com.example.bank.validation;

import com.example.bank.config.ProductConfigLoader;
import com.example.bank.dto.request.CreateAccountRequest;
import com.example.bank.config.model.SalaryProductConfig;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class SalaryProductValidator implements ProductRuleValidator {

    @Inject
    ProductConfigLoader productConfigLoader;

    @Override
    public void validate(CreateAccountRequest request) {

        SalaryProductConfig product = productConfigLoader
                .getSalaryProducts()
                .getSalaryProducts()
                .stream()
                .filter(p -> p.getCode().equals(request.getProductCode()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Invalid salary product code"));

        if (request.getAge() < product.getMinAge()) {
            throw new RuntimeException("Age below minimum for salary product");
        }
    }
}
