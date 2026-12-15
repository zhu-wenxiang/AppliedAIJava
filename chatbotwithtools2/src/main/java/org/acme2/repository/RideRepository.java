package org.acme2.repository;

import dev.langchain4j.agent.tool.Tool;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.acme2.entity.Ride;
import org.acme2.entity.RideRecord;

@ApplicationScoped
public class RideRepository implements PanacheRepository<Ride> {
    @Inject
    org.jboss.logging.Logger logger;

    @Tool("get the best ride")
    @Transactional
    public RideRecord getTheBestRideByRatings() {

        logger.info("Get The Best Ride query");

        return findAll(Sort.descending("rating"))
                .project(RideRecord.class)
                .firstResult();
    }

}
