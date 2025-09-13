package org.example.exceptions.mappers;

import org.example.config.ApiConstants;
import org.example.exceptions.Errors;
import org.example.exceptions.ValidationException;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;

public class ValidationExceptionMapper implements ExceptionMapper<ValidationException> {

    @Override
    public Response toResponse(ValidationException e) {
        return Response.status(Response.Status.BAD_REQUEST).header(ApiConstants.CONTENT_TYPE_HEADER, ApiConstants.APPLICATION_JSON).entity(
                new Errors().addError(new org.example.exceptions.Error(e.getViolationMessages()))).build();
    }
}
