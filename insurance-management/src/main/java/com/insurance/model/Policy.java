
package com.insurance.model;

public class Policy {

    private int policyId;
    private String policyName;
    private double sumInsured;

    public Policy(int policyId, String policyName, double sumInsured) {
        this.policyId = policyId;
        this.policyName = policyName;
        this.sumInsured = sumInsured;
    }

    public int getPolicyId() {
        return policyId;
    }

    public String getPolicyName() {
        return policyName;
    }

    public double getSumInsured() {
        return sumInsured;
    }
}
