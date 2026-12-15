package com.test;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;
import com.main.Shopping;
import com.main.ShoppingService;


public class ShoppingTest {
    Shopping shop = new ShoppingService();
    @BeforeMethod
    public void startTest() {
        System.out.println("Test Started");
    }
    // Login Test Cases
    @Test
    public void validLogin() {
        Assert.assertTrue(shop.login("khushi", "demo123"));
        System.out.println("Valid Login Passed");
    }
    @Test
    public void wrongPassword() {
        Assert.assertFalse(shop.login("khushi", "abc123"));
        System.out.println("Wrong Password Test Passed");
    }
    @Test
    public void wrongName() {
        Assert.assertFalse(shop.login("riya", "demo123"));
        System.out.println("Wrong Name Test Passed");
    }
    @Test
    public void emptyLogin() {
        Assert.assertFalse(shop.login("", ""));
        System.out.println("Empty Login Test Passed");
    }
    
    // Registration Test Cases
    @Test
    public void validRegister() {
        Assert.assertTrue(shop.register("riya", "riya@example.com", "riya123"));
        System.out.println("Valid Registration Passed");
    }
    @Test
    public void emptyRegister() {
        Assert.assertFalse(shop.register("", "", ""));
        System.out.println("Empty Registration Test Passed");
    }
    @Test
    public void wrongEmail() {
        Assert.assertFalse(shop.register("riya", "riyaexample.com", "riya123"));
        System.out.println("Invalid Email Test Passed");
    }
    @Test
    public void shortPassword() {
        Assert.assertFalse(shop.register("riya", "riya@example.com", "123"));
        System.out.println("Short Password Test Passed");
    }
    
    // Product Test Cases
    @Test
    public void firstProduct() {
        Assert.assertTrue(shop.product(1));
        System.out.println("First Product Test Passed");
    }
    @Test
    public void middleProduct() {
        Assert.assertTrue(shop.product(15));
        System.out.println("Middle Product Test Passed");
    }
    @Test
    public void lastProduct() {
        Assert.assertTrue(shop.product(30));
        System.out.println("Last Product Test Passed");
    }
    @Test
    public void wrongProduct() {
        Assert.assertFalse(shop.product(31));
        System.out.println("Invalid Product Test Passed");
    }
    
    // Logout Test Cases
    @Test
    public void validLogout() {
        Assert.assertTrue(shop.logout(true));
        System.out.println("Valid Logout Passed");
    }
    @Test
    public void invalidLogout() {
        Assert.assertFalse(shop.logout(false));
        System.out.println("Invalid Logout Test Passed");
    }
    @AfterMethod
    public void endTest() {
        System.out.println("Test Completed");
    }
}