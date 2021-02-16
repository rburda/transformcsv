package com.rb.crisp.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import org.apache.commons.lang3.builder.ToStringBuilder;

public class NoopFormatter implements ColumnFormatter {

    @JsonCreator
    public NoopFormatter() { }

    public String getValue(String input) {
        return input;
    }

    public String toString() {
        return new ToStringBuilder(this).toString();
    }
}
