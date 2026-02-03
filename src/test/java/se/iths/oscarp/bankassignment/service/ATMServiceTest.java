package se.iths.oscarp.bankassignment.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import se.iths.oscarp.bankassignment.component.AccountComponent;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ATMServiceTest {
    @InjectMocks
    private ATMService atmService;

    @Mock
    private AccountComponent accountComponent;

    @Test
    public void testAccountBalance() {
        int result = atmService.accountBalance();

        verify(accountComponent).getBalance();
        assertEquals(0, result);
    }

    @Test
    public void testAccountDeposit() {
        int amount = 10;

        when(accountComponent.getBalance()).thenReturn(amount);

        atmService.accountDeposit(amount);

        verify(accountComponent).increaseBalance(amount);
        assertEquals(amount, atmService.accountBalance());
    }

    @Test
    public void testAccountDepositException() {
        int amount = -10;

        assertThrows(ATMService.InvalidAmountException.class, () ->
                atmService.accountDeposit(amount));
    }

    @Test
    public void testAccountWithdraw() {
        int amount = 10;

        when(accountComponent.getBalance()).thenReturn(20 - amount);

        atmService.accountWithdraw(amount);

        verify(accountComponent).decreaseBalance(amount);
        assertEquals(10, atmService.accountBalance());
    }

    @Test
    public void testAccountWithdrawInvalidAmountException() {
        int amount = 0;

        assertThrows(ATMService.InvalidAmountException.class, () ->
                atmService.accountWithdraw(amount));
    }

    @Test
    public void testAccountWithdrawMaxWithdrawalExceededException() {
        int amount = 1000;

        assertThrows(ATMService.MaxWithdrawalExceededException.class, () ->
                atmService.accountWithdraw(amount));
    }

    @Test
    public void testAccountWithdrawInsufficientFundsException() {
        int amount = 10;

        assertThrows(ATMService.InsufficientFundsException.class, () ->
                atmService.accountWithdraw(amount));
    }
}
