package me.vyashemang;

import lombok.Data;

@Data
public class User implements Observer{

    private String name;
    private String email;
    Calendar calendar;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    @Override
    public void update(String message) {
        System.out.println("Email received to " + this.name);
    }
}
