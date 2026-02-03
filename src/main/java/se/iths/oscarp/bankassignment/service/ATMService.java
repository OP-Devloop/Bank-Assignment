package se.iths.oscarp.bankassignment.service;

import org.springframework.stereotype.Service;
import se.iths.oscarp.bankassignment.component.AccountComponent;

@Service
public class ATMService {
    private final AccountComponent accountComponent;
    private int MaxAmount = 500;

    public ATMService(AccountComponent accountComponent) {
        this.accountComponent = accountComponent;
    }

    public void accountDeposit(int amount) {
        if (amount <= 0) {
            throw new InvalidAmountException("Invalid amount");
        }
        accountComponent.increaseBalance(amount);
    }

    public void accountWithdraw(int amount) {

        if (amount <= 0) {
            throw new InvalidAmountException("Invalid amount");
        }

        if (amount > MaxAmount) {
            throw new MaxWithdrawalExceededException("Max Withdrawal Exceeded");
        }

        if (accountComponent.getBalance() < amount) {
            throw new InsufficientFundsException("Insufficient funds");
        }

        accountComponent.decreaseBalance(amount);
    }

    public int accountBalance() {
        return accountComponent.getBalance();
    }

    public class InvalidAmountException extends RuntimeException {
        public InvalidAmountException(String message) {
            super(message);
        }
    }

    public class MaxWithdrawalExceededException extends RuntimeException {
        public MaxWithdrawalExceededException(String message) {
            super(message);
        }
    }

    public class InsufficientFundsException extends RuntimeException {
        public InsufficientFundsException(String message) {
            super(message);
        }
    }
}
