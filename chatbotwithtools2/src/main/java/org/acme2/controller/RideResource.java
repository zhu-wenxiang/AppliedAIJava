package org.acme2.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import org.acme2.ai.ThemeParkChatBot;
import org.acme2.entity.Ride;
import org.acme2.entity.RideRecord;
import org.acme2.redis.WaitingTime;
import org.acme2.repository.RideRepository;

import java.util.Map;

@Path("/ride")
public class RideResource {
    @Inject
    RideRepository rideRepository;

    @Inject
    WaitingTime waitingTime;

    //@io.quarkus.runtime.Startup
    @jakarta.transaction.Transactional
    public void populateData() {
        insertRides();
    }

    private void insertRides() {
        Ride r1 = new Ride();
        r1.name = "Oncharted. My Penitence";
        r1.rating = 5.0;

        rideRepository.persist(r1);

        waitingTime.setRandomWaitingTime(r1.name);


        Ride r2 = new Ride();
        r2.name = "Dragon Fun";
        r2.rating = 4.9;

        rideRepository.persist(r2);

        waitingTime.setRandomWaitingTime(r2.name);
    }

    @Inject
    ThemeParkChatBot themeParkChatBot;

    @GET
    @Path("/chat/best")
    public String askForTheBest() {
        return this.themeParkChatBot
                .chat("What is the best ride at the moment?");
    }

    @GET
    @Path("/chat/waiting")
    public String askForWaitingTime() {
        return this.themeParkChatBot
                .chat("What is the waiting time for Dragon Fun ride?");
    }



    @GET
    @Path("/chat/nomem")
    public String askForBoth() {
        return this.themeParkChatBot.chat("What is the waiting time for that?");
    }

    @GET
    @Path("/best")
    public RideRecord getBestRide() {
        return rideRepository.getTheBestRideByRatings();
    }

    @GET
    @Path("/waitingtimes")
    public Map<String, Long> getWaitingTimes() {
        return waitingTime.getWaitingTimes();
    }


}
