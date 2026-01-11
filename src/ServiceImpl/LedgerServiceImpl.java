package ServiceImpl;

import java.sql.ResultSet;

import com.ledger.dao.LedgerDao;
import com.ledger.dao.UserDao;
import com.ledger.daoImpl.LedgerDaoImpl;
import com.ledger.daoImpl.UserDaoImpl;
import com.ledger.model.User;
import com.ledger.service.LedgerService;

public class LedgerServiceImpl implements LedgerService {

    UserDao userDao = new UserDaoImpl();
    LedgerDao ledgerDao = new LedgerDaoImpl();

    public void addCustomer(String ownerMobile, String name, String mobile) throws Exception {
        User u = new User();
        u.setName(name);
        u.setMobile(mobile);
        u.setRole("CUSTOMER");
        u.setOwnerMobile(ownerMobile);
        userDao.save(u);
        System.out.println("Customer Added ✅");
    }

    public void addExpense(String mobile, String desc, double amt) throws Exception {
        ledgerDao.addExpense(mobile, desc, amt);
        System.out.println("Expense Added ✅");
    }

    public void viewLedger(String mobile) throws Exception {
        ResultSet rs = ledgerDao.getLedger(mobile);
        double total = 0;
        System.out.println("Date\t\tItem\tAmount");
        while (rs.next()) {
            System.out.println(
                rs.getTimestamp("entry_time")+"  "+
                rs.getString("description")+"  "+
                rs.getDouble("amount"));
            total += rs.getDouble("amount");
        }
        System.out.println("--------------------");
        System.out.println("Total Due: " + total);
    }
}
