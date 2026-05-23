package com.secureapp.service;

import at.favre.lib.crypto.bcrypt.BCrypt;

public final class PasswordService {
    private PasswordService() {}

    public static String hashPassword(String plainPassword) {
        return BCrypt.withDefaults().hashToString(12, plainPassword.toCharArray());
    }

    public static boolean verifyPassword(String plainPassword, String passwordHash) {
        BCrypt.Result result = BCrypt.verifyer().verify(plainPassword.toCharArray(), passwordHash);
        return result.verified;
    }
}
