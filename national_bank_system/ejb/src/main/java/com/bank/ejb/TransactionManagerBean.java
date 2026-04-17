package com.bank.ejb;

import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;

//import javax.ejb.Stateless;
//import javax.annotation.security.RolesAllowed;
//import javax.ejb.TransactionAttribute;
//import javax.ejb.TransactionAttributeType;

@Stateless
@RolesAllowed("Manager")
public class TransactionManagerBean {

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public void processTransaction(String accNo, double amount) {
        // Example transaction logic
        System.out.println("Processing transaction for: " + accNo);
    }
}
