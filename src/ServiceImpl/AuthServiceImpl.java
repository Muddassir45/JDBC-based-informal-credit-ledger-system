package ServiceImpl;

import com.ledger.dao.UserDao;
import com.ledger.daoImpl.UserDaoImpl;
import com.ledger.model.User;
import com.ledger.service.AuthService;

public class AuthServiceImpl implements AuthService {

    UserDao userDao = new UserDaoImpl();

    public void registerOwner(String name, String mobile) throws Exception {
        User u = new User();
        u.setName(name);
        u.setMobile(mobile);
        u.setRole("OWNER");
        userDao.save(u);
        System.out.println("Owner Registered ✅");
    }

    public User login(String mobile) throws Exception {
        return userDao.findByMobile(mobile);
    }
}
