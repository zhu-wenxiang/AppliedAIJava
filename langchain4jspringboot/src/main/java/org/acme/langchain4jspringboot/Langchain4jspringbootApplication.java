package org.acme.langchain4jspringboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Langchain4jspringbootApplication {

//    @Autowired
//    static TriageService triageService;

    public static void main(String[] args) {
        SpringApplication.run(Langchain4jspringbootApplication.class, args);
//        String claim1="I love the service you offer";
//        String claim2="I couldn't resolve my problem,I need to wait for 2 hours to be attended and no solution yet,the service is horrible. I hate your bank";
//
//        Evaluation evla=triageService.triage(claim1);
//        System.out.println(evla);
    }

}
