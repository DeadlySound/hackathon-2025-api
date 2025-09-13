package org.example.config;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.json.JsonWriteFeature;
import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.jaxrs.json.JacksonJsonProvider;
import org.apache.cxf.jaxrs.JAXRSServerFactoryBean;
import org.apache.cxf.jaxrs.lifecycle.ResourceProvider;
import org.apache.cxf.jaxrs.lifecycle.SingletonResourceProvider;
import org.apache.cxf.jaxrs.openapi.OpenApiFeature;
import org.apache.cxf.rs.security.cors.CrossOriginResourceSharingFilter;
import org.example.api.TemplateApi;
import org.example.exceptions.mappers.BadRequestExceptionMapper;
import org.example.exceptions.mappers.NotFoundExceptionMapper;
import org.example.exceptions.mappers.ValidationExceptionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableAsync;

import java.util.List;

@Configuration
@ComponentScan(basePackages = "org.example")
@EnableAsync
@EnableAspectJAutoProxy
public class ApiConfig {

    @Value("${api.address}")
    private String address;

    @Autowired
    private TemplateApi templateApi;

    @Bean
    public ObjectMapper objectMapper() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.getFactory().configure(JsonWriteFeature.ESCAPE_NON_ASCII.mappedFeature(), true);
        mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        mapper.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        mapper.disable(MapperFeature.AUTO_DETECT_IS_GETTERS);
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        mapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
        return mapper;
    }

    @Bean
    public JAXRSServerFactoryBean factoryBean() {
        JAXRSServerFactoryBean factoryBean = new JAXRSServerFactoryBean();
        factoryBean.setAddress(address);
        factoryBean.setResourceProviders(getResourceProviders());
        factoryBean.setProviders(getProviders());
        OpenApiFeature feature = new OpenApiFeature();
        feature.setTitle("templateAPI");
        feature.setUseContextBasedConfig(true);
        feature.setScan(false);
        feature.setScannerClass("io.swagger.v3.jaxrs2.integration.JaxrsApplicationScanner");
        factoryBean.getFeatures().add(feature);
        return factoryBean;
    }

    private List<Object> getProviders() {
        return List.of(new JacksonJsonProvider(objectMapper()), new NotFoundExceptionMapper(), new BadRequestExceptionMapper(),
                new ValidationExceptionMapper(), new CrossOriginResourceSharingFilter());
    }

    private List<ResourceProvider> getResourceProviders() {
        return List.of(new SingletonResourceProvider(templateApi));
    }
}