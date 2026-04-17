package com.bank.core.util;

public class ValidationUtil {
    public static boolean isValidAccountNumber(String accNo) {
        return accNo != null && accNo.matches("\\d{10}");
    }
}
