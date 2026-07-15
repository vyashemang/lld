package me.vyashemang.auth;

public class TwoFactorAuth implements Authentication{
    @Override
    public boolean authenticate(String inputPassword, String realPassword) {
        return inputPassword.equals(realPassword + "123");
    }
}
