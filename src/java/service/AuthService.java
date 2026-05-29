package service;

import dao.UserDAO;
import model.UserDTO;

public class AuthService {

    private final UserDAO userDAO = new UserDAO();

    public UserDTO checkLogin(String email, String password) throws Exception {
        if (email == null || password == null) {
            return null;
        }

        email = email.trim();
        password = password.trim();

        if (email.isEmpty() || password.isEmpty()) {
            return null;
        }

        return userDAO.login(email, password);
    }
}