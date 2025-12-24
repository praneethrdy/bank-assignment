package com.example.bank.config;

import com.example.bank.config.model.SalaryProductsConfig;
import com.example.bank.config.model.StudentProductsConfig;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProductConfigLoader {

    @Inject
    SalaryProductsConfig salaryProductsConfig;

    @Inject
    StudentProductsConfig studentProductsConfig;

    public SalaryProductsConfig getSalaryProducts() {
        return salaryProductsConfig;
    }

    public StudentProductsConfig getStudentProducts() {
        return studentProductsConfig;
    }
}
