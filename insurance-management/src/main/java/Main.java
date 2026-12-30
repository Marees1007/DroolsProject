
import com.insurance.model.Customer;
import com.insurance.model.Policy;
import com.insurance.model.PolicyTransaction;

import com.insurance.rules.DroolsRunner;
import com.insurance.service.InsuranceService;
import com.insurance.dao.InsuranceRepository;

public class Main {

    public static void main(String[] args) {

        InsuranceService service = new InsuranceService();

        InsuranceRepository repository =
                new InsuranceRepository();

        // First customer
        Customer customer =
                new Customer(1, "Marees", 20);

        Policy policy =
                new Policy(101, "Health Insurance", 500000);

        processApplication(
                customer, policy, 1001, service, repository
        );

        // Second customer
        Customer customer1 =
                new Customer(2, "Revan", 45);

        Policy policy1 =
                new Policy(102, "Health Insurance", 500000);

        processApplication(
                customer1, policy1, 1002, service, repository
        );

        // Display all transactions
        System.out.println("\n--- ALL TRANSACTIONS ---");

        service.displayTransactions();
    }

    public static void processApplication(
            Customer customer,
            Policy policy,
            int transactionId,
            InsuranceService service,
            InsuranceRepository repository) {

        // Step 1: Execute Drools rules
        DroolsRunner runner = new DroolsRunner();

        runner.executeRules(customer, policy);

        // Step 2: Get the result
        double premium = customer.getPremium();

        String status = customer.isEligible()
                ? "APPROVED" : "REJECTED";

        // Step 3: Display insurance result
        System.out.println("\n--- INSURANCE RESULT ---");

        System.out.println(
                "Customer: " + customer.getName());

        System.out.println(
                "Eligibility: " + status);

        System.out.println(
                "Premium: Rs. " + premium);

        System.out.println(
                "Message: " + customer.getDecisionMessage());

        // Step 4: Save customer and policy in MySQL
        repository.saveCustomer(customer);

        repository.savePolicy(policy);

        // Step 5: Create transaction
        PolicyTransaction transaction =
                new PolicyTransaction(
                        transactionId,
                        customer,
                        policy,
                        premium,
                        status
                );

        // Step 6: Save transaction in MySQL
        repository.saveTransaction(transaction);

        // Step 7: Keep transaction in ArrayList
        service.addTransaction(transaction);
    }
}
