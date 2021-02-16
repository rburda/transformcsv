package com.rb.crisp.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.rb.crisp.exception.RowParseException;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = DateFormatter.class, name="date"),
        @JsonSubTypes.Type(value = NoopFormatter.class, name="noop"),
        @JsonSubTypes.Type(value = NumberFormatter.class, name="number"),
})
public interface ColumnFormatter {
    String getValue(String input) throws RowParseException;

}