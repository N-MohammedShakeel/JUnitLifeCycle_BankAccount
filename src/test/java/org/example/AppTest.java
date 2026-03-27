package org.example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

public class AppTest
{
    static BankAccount account = null;
    @BeforeAll
    static void setUp(){
        System.out.println("Database Connection Successful");
        openAccount();
    }

    @BeforeEach
    void checkMinBalance(){
        double balance = account.getBalance();
        assertTrue(balance >= 1500);
    }

    static void openAccount(){
        account = new BankAccount("ms", "ms@gmail.com", 1500);
        System.out.println("Account Created Successfully");
    }

    @Test
    void testDeposit() {
        account.deposit(500);
        assertEquals(2000, account.getBalance());

    }

    @Test
    void testWithdraw() {
        int amtToWithdraw = 300;
        account.withdraw(amtToWithdraw);
        assertEquals(1200 + amtToWithdraw, account.getBalance());
    }

    @AfterEach
    void cleanUp() {
        System.out.println("Clean up done");
    }

    @AfterAll
    static void cleanUpAll() {
        System.out.println("Closed Database Connection");
    }
}
