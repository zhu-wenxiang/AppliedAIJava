package org.acme.langchain4jspringboot;

import org.acme.langchain4jspringboot.aiservice.Evaluation;
import org.acme.langchain4jspringboot.aiservice.TriageService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class Langchain4jspringbootApplicationTests {


    @Autowired
    TriageService triageService;

    @Test
    void contextLoads() {
        String claim1="I love the service you offer";
        String claim2="I couldn't resolve my problem,I need to wait for 2 hours to be attended and no solution yet,the service is horrible. I hate your bank";

        System.out.println(claim1);
        Evaluation evla=triageService.triage(claim1);
        System.out.println(evla);

    }

}
