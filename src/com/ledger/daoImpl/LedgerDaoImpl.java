package com.ledger.daoImpl;

import java.sql.*;

import com.ledger.dao.LedgerDao;
import com.ledger.db.DBConnection;

public class LedgerDaoImpl implements LedgerDao {

    public void addExpense(String mobile, String desc, double amt) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO ledger(customer_mobile,description,amount) VALUES(?,?,?)");
        ps.setString(1, mobile);
        ps.setString(2, desc);
        ps.setDouble(3, amt);
        ps.executeUpdate();
    }

    public ResultSet getLedger(String mobile) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "SELECT description,amount,entry_time FROM ledger WHERE customer_mobile=? ORDER BY entry_time");
        ps.setString(1, mobile);
        return ps.executeQuery();
    }
}
