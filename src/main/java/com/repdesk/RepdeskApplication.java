package com.repdesk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.Arrays;

@SpringBootApplication
@EnableJpaAuditing
public class RepdeskApplication {

    public static void main(String[] args) {
        boolean adminProvisioning = isAdminProvisioning(args);
        SpringApplication application = new SpringApplication(RepdeskApplication.class);
        if (adminProvisioning) {
            application.setWebApplicationType(WebApplicationType.NONE);
        }

        ConfigurableApplicationContext context = application.run(args);
        if (adminProvisioning) {
            System.exit(SpringApplication.exit(context));
        }
    }

    private static boolean isAdminProvisioning(String[] args) {
        return Arrays.stream(args)
                .anyMatch("--app.admin-provisioning.enabled=true"::equalsIgnoreCase);
    }
}
