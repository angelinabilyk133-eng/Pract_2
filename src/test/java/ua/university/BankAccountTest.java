package ua.university;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {

    @Test
    void depositShouldIncreaseBalance() {
        BankAccount account = new BankAccount();
        double depositAmount = 400.0;
        account.deposit(depositAmount);
        assertEquals(400.0, account.getBalance(), "Баланс должен увеличиться на сумму депозита");
    }
}
