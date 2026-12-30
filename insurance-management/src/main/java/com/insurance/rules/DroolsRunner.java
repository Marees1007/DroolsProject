
package com.insurance.rules;

import java.io.InputStream;

import org.kie.api.KieBase;
import org.kie.api.io.ResourceType;
import org.kie.internal.utils.KieHelper;

import com.insurance.model.Customer;
import com.insurance.model.Policy;

public class DroolsRunner {

    public void executeRules(Customer customer, Policy policy) {

        try {
            KieHelper kieHelper = new KieHelper();

            InputStream inputStream =
                getClass().getClassLoader()
                    .getResourceAsStream("rules/insurance-rules.drl");

            if (inputStream == null) {
                throw new RuntimeException("DRL file not found!");
            }

            kieHelper.addResource(
                org.kie.internal.io.ResourceFactory
                    .newInputStreamResource(inputStream),
                ResourceType.DRL
            );

            KieBase kieBase = kieHelper.build();

            org.kie.api.runtime.KieSession kieSession =
                kieBase.newKieSession();

            kieSession.insert(customer);
            kieSession.insert(policy);

            kieSession.fireAllRules();

            kieSession.dispose();
            inputStream.close();

        } catch (Exception e) {
            throw new RuntimeException("Drools rule execution failed!", e);
        }    }
}
