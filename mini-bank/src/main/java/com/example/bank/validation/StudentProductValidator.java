package com.example.bank.validation;

import com.example.bank.config.ProductConfigLoader;
import com.example.bank.dto.request.CreateAccountRequest;
import com.example.bank.config.model.StudentProductConfig;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class StudentProductValidator implements ProductRuleValidator {

    @Inject
    ProductConfigLoader productConfigLoader;

    @Override
    public void validate(CreateAccountRequest request) {

        StudentProductConfig product = productConfigLoader
                .getStudentProducts()
                .getStudentProducts()
                .stream()
                .filter(p -> p.getCode().equals(request.getProductCode()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Invalid student product code"));

        if (request.getAge() > product.getMaxAge()) {
            throw new RuntimeException("Age exceeds maximum for student product");
        }
    }
}
