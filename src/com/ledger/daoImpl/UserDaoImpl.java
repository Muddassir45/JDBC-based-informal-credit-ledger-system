package com.ledger.daoImpl;

import java.sql.*;

import com.ledger.dao.UserDao;
import com.ledger.db.DBConnection;
import com.ledger.model.User;

public class UserDaoImpl implements UserDao {

    public void save(User u) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO users(name,mobile,role,owner_mobile) VALUES(?,?,?,?)");
        ps.setString(1, u.getName());
        ps.setString(2, u.getMobile());
        ps.setString(3, u.getRole());
        ps.setString(4, u.getOwnerMobile());
        ps.executeUpdate();
    }

    public User findByMobile(String mobile) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
            con.prepareStatement("SELECT * FROM users WHERE mobile=?");
        ps.setString(1, mobile);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            User u = new User();
            u.setName(rs.getString("name"));
            u.setMobile(rs.getString("mobile"));
            u.setRole(rs.getString("role"));
            u.setOwnerMobile(rs.getString("owner_mobile"));
            return u;
        }
        return null;
    }

    public ResultSet findCustomersByOwner(String ownerMobile) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
            con.prepareStatement(
              "SELECT name,mobile FROM users WHERE role='CUSTOMER' AND owner_mobile=?");
        ps.setString(1, ownerMobile);
        return ps.executeQuery();
    }
}
