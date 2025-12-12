package de.thi;

import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/auftrag")
public class AuftragResource {
    @Inject
    AuftragService service;

    @POST
    @Path("/{nr}")
    public ProcessingResult process(@PathParam("nr") String nr) {
        return service.processAuftrag(nr);
    }
}
