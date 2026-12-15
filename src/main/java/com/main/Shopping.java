package com.main;

// Abstract Class - Abstraction
public abstract class Shopping {
    public abstract boolean login(String name, String pass);
    public abstract boolean register(String name, String email, String pass);
    public boolean product(int id) {
        if (id >= 1 && id <= 30) {
            return true;
        } else {
            return false;
        }
    }
    public abstract boolean payment(double amount, double total);
    public abstract boolean logout(boolean status);
}