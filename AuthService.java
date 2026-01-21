package service;

import dao.UserDao;
import model.User;
import util.PasswordUtil;
import exception.InvalidLoginException;

public class AuthService {

    private UserDao dao = new UserDao();

    public void register(String username, String password, String role) {
    String hashed = PasswordUtil.hashPassword(password);
    boolean success = dao.register(new User(username, hashed, role));

    if (success) {
        System.out.println("Registered successfully");
    } else {
        System.out.println("Registration failed");
    }
}


    public User login(String username, String password)
            throws InvalidLoginException {

        String hashed = PasswordUtil.hashPassword(password);
        User user = dao.login(username, hashed);

        if (user == null) {
            throw new InvalidLoginException("Invalid username or password");
        }
        return user;
    }
}
