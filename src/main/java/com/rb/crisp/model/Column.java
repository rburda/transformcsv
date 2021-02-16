package com.rb.crisp.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.rb.crisp.exception.RowParseException;
import org.apache.commons.lang3.builder.ReflectionToStringBuilder;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public final class Column {
    private final String name;
    private final ColumnFormatter formatter;
    private final List<RawComponent> components;

    @JsonCreator
    public Column(
            @JsonProperty("name") String name,
            @JsonProperty("formatter") ColumnFormatter formatter,
            @JsonProperty("components") List<RawComponent> components) {
        this.name = name;
        this.formatter = formatter;
        this.components = components;
    }

    public String getName() {
        return name;
    }

    public String getValue(Map<String, String> rawValues) throws RowParseException {
        StringBuilder rawInput = new StringBuilder();
        for (RawComponent rc: components) {
            rawInput.append(rc.getValue(rawValues));
        }
        return formatter.getValue(rawInput.toString());
    }

    public Collection<String> getRequiredInputColumns() {
        List<String> reqCols = new ArrayList<>();
        for (RawComponent rc: components) {
            String reqInput = rc.getRequiredInput();
            if (reqInput != null) {
                reqCols.add(reqInput);
            }
        }
        return reqCols;
    }

    @Override
    public String toString() {
        return new ReflectionToStringBuilder(this).toString();

    }
}