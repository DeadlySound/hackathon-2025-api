package org.example.api;

import org.apache.tika.exception.TikaException;
import org.example.dto.JobOfferFront;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.xml.sax.SAXException;

import javax.ws.rs.*;
import javax.ws.rs.core.Application;
import javax.ws.rs.core.Response;

import java.io.IOException;

import static org.example.utils.FileUtils.readFile;

@Produces({"application/json"})
@Consumes({"application/json", "multipart/form-data"})
@Service
@Path("/hackathon")
public class RestTemplateApi implements TemplateApi {

    @Autowired
    private org.example.service.JobOfferService jobOfferService;

    @Autowired
    private org.example.service.ApplicationService applicationService;

    @Override
    @GET
    @Path("/")
    public String getTemplate() {
        readFile();
        return "smol pp";
    }

    @Override
    @GET
    @Path("/application/1")
    public String getApplicationContent() throws Exception {
        return applicationService.readFile();
    }

    @Override
    @POST
    @Path("/jobOffer")
    public Response addJobOffer(JobOfferFront jobOfferFront) {
        return Response.ok(jobOfferService.addJobOffer(jobOfferFront)).build();
    }

    @Override
    @POST
    @Path("/jobOffer/{jobOfferId}/apply")
    public Response addApplication(Application application) {
        return Response.ok().build();
    }
}
