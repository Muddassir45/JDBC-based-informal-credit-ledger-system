package com.ledger.service;

import com.ledger.model.User;

public interface AuthService {
    void registerOwner(String name, String mobile) throws Exception;
    User login(String mobile) throws Exception;
}
