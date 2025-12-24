package com.example.bank.api;

import com.example.bank.dto.request.CreateAccountRequest;
import com.example.bank.dto.response.AccountResponse;
import com.example.bank.service.AccountService;

import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.MediaType;;

@Path("/api/v1/accounts")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AccountController {

    @Inject
    AccountService accountService;

    @POST
    public AccountResponse createAccount(CreateAccountRequest request) {
        return accountService.createAccount(request);
    }
}
