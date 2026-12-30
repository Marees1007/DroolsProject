
package com.insurance.dao;

import com.insurance.model.*;

public class InsuranceDBTest {

    public static void main(String[] args) {

        Customer customer =
            new Customer(2, "Kumar", 30);

        Policy policy =
            new Policy(102, "Health Insurance", 500000);

        PolicyTransaction transaction =
            new PolicyTransaction(
                1002,
                customer,
                policy,
                10000.0,
                "APPROVED"
            );

        InsuranceRepository repository =
            new InsuranceRepository();

        repository.saveCustomer(customer);
        repository.savePolicy(policy);
        repository.saveTransaction(transaction);
    }
}
