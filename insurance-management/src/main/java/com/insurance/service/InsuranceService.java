
package com.insurance.service;

import java.util.ArrayList;

import com.insurance.model.PolicyTransaction;

public class InsuranceService {

    private ArrayList<PolicyTransaction> transactions =
            new ArrayList<PolicyTransaction>();

    public void addTransaction(PolicyTransaction transaction) {
        transactions.add(transaction);
        System.out.println("Transaction added successfully!");
    }

    public void displayTransactions() {

        for (PolicyTransaction transaction : transactions) {

            System.out.println("Transaction ID: "
                    + transaction.getTransactionId());

            System.out.println("Customer: "
                    + transaction.getCustomer().getName());

            System.out.println("Policy: "
                    + transaction.getPolicy().getPolicyName());

            System.out.println("Premium: "
                    + transaction.getPremium());

            System.out.println("Status: "
                    + transaction.getStatus());

            System.out.println("--------------------------");
        }
    }
}
