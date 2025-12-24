package com.example.bank.validation;

import com.example.bank.dto.request.CreateAccountRequest;

public interface ProductRuleValidator {

    void validate(CreateAccountRequest request);
}
