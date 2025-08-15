package com.springframework.structure.logging.util;

import ch.qos.logback.classic.spi.ILoggingEvent;
import org.springframework.boot.json.JsonWriter;
import org.springframework.boot.logging.structured.StructuredLogFormatter;

public class CustomJsonLogger implements StructuredLogFormatter<ILoggingEvent> {

    private final JsonWriter<ILoggingEvent> writer = JsonWriter.<ILoggingEvent>of(member -> {
        member.add("level", ILoggingEvent::getLevel);
        member.add("timestamp", ILoggingEvent::getTimeStamp);
        member.add("logger", ILoggingEvent::getLoggerName);
        member.add("message", ILoggingEvent::getMessage);
    }).withNewLineAtEnd();
    @Override
    public String format(ILoggingEvent event) {
        return writer.writeToString(event);
    }
}
