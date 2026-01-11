package com.ledger.service;

public interface LedgerService {
    void addCustomer(String ownerMobile, String name, String mobile) throws Exception;
    void addExpense(String customerMobile, String desc, double amount) throws Exception;
    void viewLedger(String customerMobile) throws Exception;
}
