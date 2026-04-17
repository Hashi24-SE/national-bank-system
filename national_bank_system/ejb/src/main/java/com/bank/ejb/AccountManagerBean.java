package com.bank.ejb;

import com.bank.core.dto.AccountDTO;
import com.bank.core.interfaces.AccountManager;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.Stateless;

//import javax.ejb.Stateless;
//import javax.annotation.security.RolesAllowed;
import java.util.HashMap;
import java.util.Map;

@Stateless
@RolesAllowed({"Manager", "Clerk"})
public class AccountManagerBean implements AccountManager {

    private static Map<String, AccountDTO> accounts = new HashMap<>();

    @Override
    public AccountDTO getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    @Override
    public void deposit(String accountNumber, double amount) {
        AccountDTO acc = accounts.get(accountNumber);
        if (acc != null) {
            acc.setBalance(acc.getBalance() + amount);
        }
    }

    @Override
    public void withdraw(String accountNumber, double amount) {
        AccountDTO acc = accounts.get(accountNumber);
        if (acc != null && acc.getBalance() >= amount) {
            acc.setBalance(acc.getBalance() - amount);
        }
    }
}
