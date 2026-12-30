
package com.insurance.dao;

import com.insurance.model.Customer;

public class CustomerDBTest {

    public static void main(String[] args) {

        Customer customer =
            new Customer(1, "Arun", 25);

        InsuranceRepository repository =
            new InsuranceRepository();

        repository.saveCustomer(customer);
    }
}
