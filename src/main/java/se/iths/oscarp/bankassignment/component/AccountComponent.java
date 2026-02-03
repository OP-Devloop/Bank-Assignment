package se.iths.oscarp.bankassignment.component;

import org.springframework.stereotype.Component;

@Component
public class AccountComponent {
    private int Balance = 0;

    public void increaseBalance(int amount) {
        Balance += amount;
    }

    public void decreaseBalance(int amount) {
        Balance -= amount;
    }

    public int getBalance() {
        return Balance;
    }
}
