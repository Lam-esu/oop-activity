package com.secureapp.service;

import com.secureapp.dao.UserDAO;
import com.secureapp.model.User;

import java.sql.SQLException;
import java.util.Optional;

public class AuthService {
    private final UserDAO userDAO = new UserDAO();

    public boolean login(String username, String password) throws SQLException {
        Optional<User> userOptional = userDAO.findByUsername(username);

        if (userOptional.isEmpty()) {
            return false;
        }

        User user = userOptional.get();

        if (PasswordService.verifyPassword(password, user.getPasswordHash())) {
            Session.setCurrentUser(user);
            return true;
        }

        return false;
    }

    public void logout() {
        Session.clear();
    }
}
