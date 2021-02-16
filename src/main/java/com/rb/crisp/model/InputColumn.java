package com.rb.crisp.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.rb.crisp.exception.RowParseException;
import org.apache.commons.lang3.builder.ReflectionToStringBuilder;

import java.util.Map;

public class InputColumn implements RawComponent {

    private String name;

    @JsonCreator
    public InputColumn(@JsonProperty("name") String name) {
        this.name = name;
    }

    public String getValue(Map<String, String> rawValues) throws RowParseException {

        String value = rawValues.get(name);
        if (value == null) {
            throw new RowParseException(
                    String.format("Unable to find column (%1$s) in (%2$s)", name, rawValues.keySet()));
        }
        return value;
    }

    @Override
    public String getRequiredInput() {
        return name;
    }

    public String toString() {
        return new ReflectionToStringBuilder(this).toString();
    }
}