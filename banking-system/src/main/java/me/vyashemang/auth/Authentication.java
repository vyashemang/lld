package me.vyashemang.auth;

public interface Authentication {
    boolean authenticate(String inputPassword, String realPassword);
}
