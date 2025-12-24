
package com.example.bank.service;

import com.example.bank.dto.request.CreateAccountRequest;
import com.example.bank.dto.response.AccountResponse;

public interface AccountService {

    AccountResponse createAccount(CreateAccountRequest request);
}
