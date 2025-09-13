package org.example.api;

import org.example.dto.JobOfferFront;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.ws.rs.*;
import javax.ws.rs.core.Response;

@Produces({"application/json"})
@Consumes({"application/json", "multipart/form-data"})
@Service
@Path("/hackathon")
public class RestTemplateApi implements TemplateApi {

    @Autowired
    private org.example.service.JobOfferService jobOfferService;

    @Override
    @GET
    @Path("/")
    public String getTemplate() {
        return "smol pp";
    }

    @Override
    @POST
    @Path("/jobOffer")
    public Response addJobOffer(JobOfferFront jobOfferFront) {
        return Response.ok(jobOfferService.addJobOffer(jobOfferFront)).build();
    }
}
