package org.example.api;

import org.example.dto.JobOfferFront;

import javax.ws.rs.core.Response;

public interface TemplateApi {


    String getTemplate();

    Response addJobOffer(JobOfferFront jobOfferFront);
}
