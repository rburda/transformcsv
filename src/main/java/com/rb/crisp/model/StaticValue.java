package com.rb.crisp.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.util.Map;

public class StaticValue implements RawComponent {

    private String value;

    @JsonCreator
    public StaticValue(@JsonProperty("value") String value) {
        this.value = value;
    }

    @Override
    public String getValue(Map<String, String> rawValues) {
        return value;
    }

    @Override
    public String getRequiredInput() {
        return null;
    }

    public String toString() {
        return new ToStringBuilder(this).append("value").toString();
    }
}
