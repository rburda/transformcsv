package com.rb.crisp.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.rb.crisp.exception.RowParseException;

import java.util.Map;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = StaticValue.class, name="static"),
        @JsonSubTypes.Type(value = InputColumn.class, name="input")
})
public interface RawComponent {
    String getValue(Map<String, String> rawValues) throws RowParseException;
    String getRequiredInput();
}