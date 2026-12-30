
package com.insurance.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.insurance.database.DBConnection;
import com.insurance.model.*;

public class InsuranceRepository {

    public void saveCustomer(Customer customer) {

        String sql = "INSERT INTO customer "
                   + "(customer_id, name, age) "
                   + "VALUES (?, ?, ?)";

        try (Connection connection =
                    DBConnection.getConnection();

             PreparedStatement statement =
                    connection.prepareStatement(sql)) {

            statement.setInt(1, customer.getCustomerId());
            statement.setString(2, customer.getName());
            statement.setInt(3, customer.getAge());

            statement.executeUpdate();

            System.out.println(
                "Customer saved successfully!"
            );

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void saveTransaction(PolicyTransaction transaction) {
    	String sql = "INSERT INTO transactions "
               + "(transaction_id, customer_id, policy_id, "
               + "premium, transaction_status) VALUES (?, ?, ?, ?, ?)";
    	try (Connection connection =
                DBConnection.getConnection();

         PreparedStatement statement =
                connection.prepareStatement(sql)) {

        statement.setInt(
            1, transaction.getTransactionId());

        statement.setInt(
            2, transaction.getCustomer().getCustomerId());

        statement.setInt(
            3, transaction.getPolicy().getPolicyId());

        statement.setDouble(
            4, transaction.getPremium());

        statement.setString(
            5, transaction.getStatus());

        statement.executeUpdate();

        System.out.println(
            "Transaction saved successfully!");
        } catch (SQLException e) {
        e.printStackTrace();
     }
    }
	public void savePolicy(Policy policy) {

		String sql = "INSERT INTO policies "
	               + "(policy_id, policy_name, sum_insured) "
	               + "VALUES (?, ?, ?)";
	    	try (Connection connection =
	                DBConnection.getConnection();

	         PreparedStatement statement =
	                connection.prepareStatement(sql)) {

	        statement.setInt(1, policy.getPolicyId());
	        statement.setString(2, policy.getPolicyName());
	        statement.setDouble(3, policy.getSumInsured());

	        statement.executeUpdate();

	        System.out.println("Policy saved successfully!");

	        } catch (SQLException e) {
	        e.printStackTrace();
	        }
		
	}
}
