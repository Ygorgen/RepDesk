package com.repdesk.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/test/v1")
public class TestLogControler {

    private Logger logger = LoggerFactory.getLogger(TestLogControler.class.getName());

    @GetMapping
    public String testLog() {
        logger.debug("This is an debug log");
        logger.info("This is an info log");
        logger.warn("This is an warn log");
        logger.error("This is an error log");

        return "Logs generated successfully";
    }
}
