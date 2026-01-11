package com.ledger.dao;
import java.sql.ResultSet;

public interface LedgerDao {
    void addExpense(String customerMobile, String desc, double amount) throws Exception;
    ResultSet getLedger(String customerMobile) throws Exception;
}
