package com.main;
// Service Class - Inheritance and Method Overriding
public class ShoppingService extends Shopping {
    private Customer c = new Customer();
    public ShoppingService() {
        c.setName("khushi");
        c.setEmail("khushi@example.com");
        c.setPassword("demo123");
    }
    // Login
    @Override
    public boolean login(String name, String pass) {
        if (name.equals(c.getName()) && pass.equals(c.getPassword())) {
            return true;
        } else {
            return false;
        }
    }
    // Registration
    @Override
    public boolean register(String name, String email, String pass) {
        if (name.isEmpty()) {
            return false;
        } else if (email.contains("@") == false) {
            return false;
        } else if (email.contains(".") == false) {
            return false;
        } else if (pass.length() < 6) {
            return false;
        } else {
            return true;
        }
    }
    // Payment
    @Override
    public boolean payment(double amount, double total) {
        if (amount > 0 && amount == total) {
            return true;
        } else {
            return false;
        }
    }
    // Logout
    @Override
    public boolean logout(boolean status) {
        return status;
    }
}