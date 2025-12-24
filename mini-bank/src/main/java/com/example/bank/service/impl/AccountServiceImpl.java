package com.example.bank.service.impl;

import com.example.bank.dto.request.CreateAccountRequest;
import com.example.bank.dto.response.AccountResponse;
import com.example.bank.factory.ProductValidatorFactory;
import com.example.bank.service.AccountService;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class AccountServiceImpl implements AccountService {

    @Inject
    ProductValidatorFactory validatorFactory;

    @Override
    public AccountResponse createAccount(CreateAccountRequest request) {

        validatorFactory
                .getValidator(request.getProductType())
                .validate(request);

        AccountResponse response = new AccountResponse();
        response.setAccountNumber(request.getAccountNumber());
        response.setProductCode(request.getProductCode());
        response.setProductType(request.getProductType());
        response.setName(request.getName());
        response.setAge(request.getAge());
        response.setBalance(0);

        return response;
    }
}
