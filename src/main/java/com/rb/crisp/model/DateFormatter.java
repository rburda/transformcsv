package com.rb.crisp.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.rb.crisp.exception.RowParseException;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class DateFormatter implements ColumnFormatter {

    private DateTimeFormatter inputFormatter;
    private DateTimeFormatter outputFormatter;

    @JsonCreator
    public DateFormatter(
            @JsonProperty("inputPattern") String inputPattern,
            @JsonProperty("outputPattern") String outputPattern) {
        inputFormatter = DateTimeFormatter.ofPattern(inputPattern);
        outputFormatter = DateTimeFormatter.ofPattern(outputPattern);
    }

    @Override
    public String getValue(String input) throws RowParseException {
        try {
            LocalDate dt = LocalDate.parse(input, inputFormatter);
            return outputFormatter.format(dt);
        } catch (Exception e) {
            throw new RowParseException(
                    String.format("Unable to parse input: %1$s", input));
        }
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this).toString();
    }
}