package me.vyashemang.auth;

public class PasswordAuth implements Authentication{
    @Override
    public boolean authenticate(String inputPassword, String realPassword) {
        return inputPassword.equals(realPassword);
    }
}
