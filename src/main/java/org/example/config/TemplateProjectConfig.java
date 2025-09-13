package org.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;
import org.springframework.core.Ordered;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

@Configuration
@ComponentScan(basePackages = "works.buddy.alternatives")
@Import({HibernateConfig.class, ApiConfig.class, DataSourceConfig.class,
        Migration.DbmConfig.class})
public class TemplateProjectConfig {

    @Bean
    public static PropertySourcesPlaceholderConfigurer propertySourcesPlaceholderConfigurer() {
        PropertySourcesPlaceholderConfigurer configurer = new PropertySourcesPlaceholderConfigurer();
        configurer.setLocations(getResources());
        configurer.setNullValue("@null");
        configurer.setFileEncoding("UTF-8");
        configurer.setOrder(Ordered.LOWEST_PRECEDENCE);
        return configurer;
    }

    private static Resource[] getResources() {
        return new ClassPathResource[]{new ClassPathResource("hibernate.properties")
                , new ClassPathResource("api.properties"), new ClassPathResource("messages.properties"),
                new ClassPathResource("application.properties")};
    }
}
