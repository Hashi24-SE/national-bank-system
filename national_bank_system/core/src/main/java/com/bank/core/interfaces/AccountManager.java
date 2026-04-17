package com.bank.core.interfaces;

import com.bank.core.dto.AccountDTO;
import jakarta.ejb.Remote;


@Remote
public interface AccountManager {
    AccountDTO getAccount(String accountNumber);
    void deposit(String accountNumber, double amount);
    void withdraw(String accountNumber, double amount);
}
