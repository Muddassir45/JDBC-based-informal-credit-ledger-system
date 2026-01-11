package com.ledger.dao;
import java.sql.ResultSet;

import com.ledger.model.User;

public interface UserDao {
    void save(User user) throws Exception;
    User findByMobile(String mobile) throws Exception;
    ResultSet findCustomersByOwner(String ownerMobile) throws Exception;
}
