package com.example.bank.factory;

import com.example.bank.validation.ProductRuleValidator;
import com.example.bank.validation.SalaryProductValidator;
import com.example.bank.validation.StudentProductValidator;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProductValidatorFactory {

    @Inject
    SalaryProductValidator salaryValidator;

    @Inject
    StudentProductValidator studentValidator;

    public ProductRuleValidator getValidator(String productType) {

        if ("SALARY".equalsIgnoreCase(productType)) {
            return salaryValidator;
        }

        if ("STUDENT".equalsIgnoreCase(productType)) {
            return studentValidator;
        }

        throw new RuntimeException("Invalid product type");
    }
}
