package org.acme.fraudclient;

import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import org.acme.pojo.FraudResponse;
import org.acme.pojo.TransactionDetails;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/inference")
    @RegisterRestClient(configKey = "fraud-model")
    public interface FraudDetectionService {

        @POST
        FraudResponse isFraud(TransactionDetails transactionDetails);
    }