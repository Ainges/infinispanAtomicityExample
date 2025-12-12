package de.thi;

import io.quarkus.infinispan.client.Remote;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.infinispan.client.hotrod.RemoteCache;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ApplicationScoped
public class AuftragService {

    @Inject
    @Remote("default")
    RemoteCache<String, String> cache;

    //slf4j logger
    private static final Logger log = LoggerFactory.getLogger(AuftragService.class);

    public ProcessingResult processAuftrag(String auftragsNr) {

        String previous = cache
                .withFlags(org.infinispan.client.hotrod.Flag.FORCE_RETURN_VALUE)
                .putIfAbsent(auftragsNr, "STARTED");

        if (previous == null) {
            startAuftrag(auftragsNr);
            log.info("STARTED");
            return ProcessingResult.STARTED;
        } else {
            log.info("ALREADY_PROCESSED");
            return ProcessingResult.ALREADY_PROCESSED;
        }
    }

    private void startAuftrag(String auftragsNr) {
    }
}

