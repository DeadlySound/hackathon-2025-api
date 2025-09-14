package org.example.api;

import org.example.dto.JobOfferFront;

import javax.ws.rs.core.Application;
import javax.ws.rs.core.Response;

public interface TemplateApi {


    String getTemplate();

    String getApplicationContent() throws Exception;

    Response addJobOffer(JobOfferFront jobOfferFront);

    Response addApplication(Application application);
}
