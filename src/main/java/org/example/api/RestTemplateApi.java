package org.example.api;

import org.springframework.stereotype.Service;

import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;

@Produces({"application/json"})
@Consumes({"application/json", "multipart/form-data"})
@Service
@Path("template")
public class RestTemplateApi implements TemplateApi {

    @Override
    @GET
    @Path("/")
    public String getTemplate() {
        return "smol pp";
    }
}
