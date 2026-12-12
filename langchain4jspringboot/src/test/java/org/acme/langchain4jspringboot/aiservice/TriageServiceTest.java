package org.acme.langchain4jspringboot.aiservice;

import dev.langchain4j.model.chat.ChatModel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class TriageServiceTest {

    @Autowired
    TriageService triageService;

    @Autowired
    ChatModel triageModel;

    @Test
    public void testTriage() {
        String claim1="I love the service you offer";
        String claim2="I couldn't resolve my problem,I need to wait for 2 hours to be attended and no solution yet,the service is horrible. I hate your bank";

        Evaluation evla=triageService.triage(claim1);
        System.out.println(evla);


    }

}
