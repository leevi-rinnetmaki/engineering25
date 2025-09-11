package week3Account;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AccountTest {

    @Test
    void deposit() {
        Account account = new Account();
        assertEquals(0,account.money,0);
        account.deposit(10);
        assertEquals(10,account.money,0);
        account.deposit(1.234D);
        assertEquals(11.234D, account.money, 0);
        account.deposit(-1);
        assertEquals(11.234D, account.money, 0);
    }

    @Test
    void withdraw() {
        Account account = new Account();
        assertEquals(0,account.money,0);
        account.withdraw(1);
        assertEquals(0,account.money,0);
        account.withdraw(-1);
        assertEquals(0,account.money,0);
        account.deposit(10);
        assertEquals(10,account.withdraw(10),0);
    }

    @Test
    void getBalance() {
        Account account = new Account();
        assertEquals(0,account.getBalance(),0);
        assertEquals(account.money, account.getBalance(), 0);
        account.deposit(10);
        assertEquals(10, account.getBalance(), 0);
        assertEquals(account.money, account.getBalance(), 0);
        account.money = 5.3;
        assertEquals(5.3, account.getBalance(), 0);
    }
}