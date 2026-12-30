
package com.insurance.api;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import com.insurance.dao.InsuranceRepository;
import com.insurance.model.Customer;
import com.insurance.model.Policy;
import com.insurance.model.PolicyTransaction;
import com.insurance.rules.DroolsRunner;

public class InsuranceApiServer {

    private static final Gson gson = new Gson();

    private static final InsuranceRepository repository =
            new InsuranceRepository();

    public static void main(String[] args) throws IOException {

        HttpServer server = HttpServer.create(
                new InetSocketAddress(8080), 0);

        // Customer registration endpoint
        server.createContext("/api/customers",
                InsuranceApiServer::handleCustomerRequest);

        // Policy application endpoint
        server.createContext("/api/policies/apply",
                InsuranceApiServer::handlePolicyApplication);

        server.start();

        System.out.println(
                "Insurance API Server started at port 8080");
    }

    // POST /api/customers
    private static void handleCustomerRequest(
            HttpExchange exchange) throws IOException {

        if (!"POST".equalsIgnoreCase(
                exchange.getRequestMethod())) {

            sendResponse(exchange, 405,
                    "{\"message\":\"Only POST method is allowed\"}");
            return;
        }

        try {
            JsonObject json = readJson(exchange);

            int customerId =
                    json.get("customerId").getAsInt();

            String name =
                    json.get("name").getAsString();

            int age =
                    json.get("age").getAsInt();

            Customer customer =
                    new Customer(customerId, name, age);

            repository.saveCustomer(customer);

            JsonObject response = new JsonObject();

            response.addProperty("message",
                    "Customer registered successfully");

            response.addProperty("customerId", customerId);
            response.addProperty("name", name);

            sendResponse(exchange, 201,
                    gson.toJson(response));


        } catch (Exception e) {
            e.printStackTrace();

            sendResponse(exchange, 500,
                    "{\"message\":\"Customer registration failed\"}");
        }
    }

    // POST /api/policies/apply
    private static void handlePolicyApplication(
            HttpExchange exchange) throws IOException {

        if (!"POST".equalsIgnoreCase(
                exchange.getRequestMethod())) {

            sendResponse(exchange, 405,
                    "{\"message\":\"Only POST method is allowed\"}");
            return;
        }

        try {
            JsonObject json = readJson(exchange);

            // Customer details
            int customerId =
                    json.get("customerId").getAsInt();

            String name =
                    json.get("name").getAsString();

            int age =
                    json.get("age").getAsInt();

            // Policy details
            int policyId =
                    json.get("policyId").getAsInt();

            String policyName =
                    json.get("policyName").getAsString();

            double sumInsured =
                    json.get("sumInsured").getAsDouble();

            // Transaction details
            int transactionId =
                    json.get("transactionId").getAsInt();

            // Create customer and policy objects
            Customer customer =
                    new Customer(customerId, name, age);

            Policy policy =
                    new Policy(policyId, policyName, sumInsured);

            // Execute Drools rules
            DroolsRunner runner = new DroolsRunner();

            runner.executeRules(customer, policy);

            // Get Drools result
            String status = customer.isEligible()
                    ? "APPROVED" : "REJECTED";

            double premium = customer.getPremium();

            // Create transaction
            PolicyTransaction transaction =
                    new PolicyTransaction(
                            transactionId,
                            customer,
                            policy,
                            premium,
                            status);

            // Save records in MySQL
            repository.saveCustomer(customer);
            repository.savePolicy(policy);
            repository.saveTransaction(transaction);

            // Prepare response
            JsonObject response = new JsonObject();

            response.addProperty("message",
                    "Policy application processed successfully");

            response.addProperty("transactionId",
                    transactionId);

            response.addProperty("customerId",
                    customerId);

            response.addProperty("customerName",
                    name);

            response.addProperty("policyId",
                    policyId);

            response.addProperty("policyName",
                    policyName);

            response.addProperty("eligibility",
                    status);

            response.addProperty("premium",
                    premium);

            response.addProperty("decisionMessage",
                    customer.getDecisionMessage());

            sendResponse(exchange, 201,
                    gson.toJson(response));

        } catch (Exception e) {
            e.printStackTrace();

            sendResponse(exchange, 500,
                    "{\"message\":\"Policy application failed\"}");
        }
    }

    // Read JSON request body (Java 8 compatible)
    private static JsonObject readJson(
            HttpExchange exchange) throws IOException {

        InputStream input = exchange.getRequestBody();

        ByteArrayOutputStream buffer =
                new ByteArrayOutputStream();

        byte[] data = new byte[1024];

        int bytesRead;

        while ((bytesRead = input.read(data)) != -1) {
            buffer.write(data, 0, bytesRead);
        }

        String requestBody = new String(
                buffer.toByteArray(),
                StandardCharsets.UTF_8);

        return new JsonParser()
                .parse(requestBody)
                .getAsJsonObject();
    }

    // Send JSON response
    private static void sendResponse(
            HttpExchange exchange,
            int statusCode,
            String response) throws IOException {

        byte[] responseBytes =
                response.getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders().set(
                "Content-Type",
                "application/json; charset=UTF-8");

        exchange.sendResponseHeaders(
                statusCode, responseBytes.length);

        try (OutputStream output =
                exchange.getResponseBody()) {

            output.write(responseBytes);
        }
    }
}
