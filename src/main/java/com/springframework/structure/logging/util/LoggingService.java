package com.springframework.structure.logging.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class LoggingService implements CommandLineRunner {

    Logger log = LoggerFactory.getLogger(LoggingService.class);

    @Override
    public void run(String... args) throws Exception {
        log.trace("tracing log message");
        log.info("info log message");
        log.debug("debug log message");
        log.error("error log message");
        log.warn("warn log message");
    }
}
