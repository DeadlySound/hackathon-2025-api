package org.example.exceptions.mappers;

import org.example.config.ApiConstants;
import org.example.exceptions.Errors;
import org.example.exceptions.NotFoundException;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;

public class NotFoundExceptionMapper implements ExceptionMapper<NotFoundException> {

    @Override
    public Response toResponse(NotFoundException e) {
        return Response.status(Response.Status.NOT_FOUND).header(ApiConstants.CONTENT_TYPE_HEADER, ApiConstants.APPLICATION_JSON).entity(
                new Errors().addError(new org.example.exceptions.Error(e.getMessage()))).build();
    }
}
