package com.springframework.structure.logging.util;

import ch.qos.logback.classic.spi.ILoggingEvent;
import org.springframework.boot.logging.structured.StructuredLogFormatter;

public class CustomKeyValueLogger implements StructuredLogFormatter<ILoggingEvent> {
    @Override
    public String format(ILoggingEvent event) {
        return String.format(
                "timestamp=%s, level=%s, thread=%s, message=%s \n",
                event.getTimeStamp(), event.getLevel(), event.getThreadName(), event.getMessage()
        );
    }
}
