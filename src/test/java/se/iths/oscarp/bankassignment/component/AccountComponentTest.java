package se.iths.oscarp.bankassignment.component;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class AccountComponentTest {
    private AccountComponent accountComponent;

    @BeforeEach
    public void setUp() {
        accountComponent = new AccountComponent();
    }

    @Test
    public void testAccountBalanceIsZero() {
        int result = accountComponent.getBalance();

        assertEquals(0, result);
    }

    @Test
    public void testIncreaseBalance() {

        accountComponent.increaseBalance(100);
        int result = accountComponent.getBalance();

        assertEquals(100, result);
    }

    @Test
    public void testdecreaseBalance() {

        accountComponent.decreaseBalance(100);
        int result = accountComponent.getBalance();

        assertEquals(-100, result);
    }

    @Test
    public void testIncreaseBalanceAndDecreaseBalance() {

        accountComponent.increaseBalance(100);
        accountComponent.decreaseBalance(25);
        int result = accountComponent.getBalance();

        assertEquals(75, result);
    }
}
