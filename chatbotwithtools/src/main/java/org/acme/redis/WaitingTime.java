package org.acme.redis;

import dev.langchain4j.agent.tool.Tool;
import io.quarkus.redis.datasource.RedisDataSource;
import io.quarkus.redis.datasource.value.ValueCommands;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.jboss.logging.Logger;

@ApplicationScoped
public class WaitingTime {
    @Inject
    DurationGenerator durationGenerator;

    @Inject
    Logger logger;

    private final ValueCommands<String, Long> timeCommands;

    public WaitingTime(RedisDataSource ds) {
        this.timeCommands = ds.value(Long.class);
    }

    public void setRandomWaitingTime(String attraction) {
        this.setWaitingTime(attraction,
                this.durationGenerator.randomDurantion());
    }

    public void setWaitingTime(String attraction, long waitingTime) {
        this.timeCommands.set(attraction, waitingTime);
    }

    @Tool("get the waiting time for the given ride name")
    public long getWaitingTime(String attraction) {

        logger.infof("Gets waiting time for %s", attraction);

        return this.timeCommands.get(attraction);
    }

}
