
package com.insurance.model;

public class PolicyTransaction {

    private int transactionId;
    private Customer customer;
    private Policy policy;
    private String status;
    private double premium;

    public PolicyTransaction(int transactionId,Customer customer,Policy policy,double premium,String status) {

        this.transactionId = transactionId;
        this.customer = customer;
        this.policy = policy;
        this.status = status;
        this.premium= premium;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Policy getPolicy() {
        return policy;
    }
    public String getStatus() {
        return status;
    }
    public double getPremium()
    {
    	return premium;
    }
}
