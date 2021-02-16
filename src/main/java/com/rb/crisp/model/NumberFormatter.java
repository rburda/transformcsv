package com.rb.crisp.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.rb.crisp.exception.RowParseException;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;

public class NumberFormatter implements ColumnFormatter {

    private DecimalFormat inputFormatter;
    private DecimalFormat outputFormatter;

    @JsonCreator
    public NumberFormatter(
            @JsonProperty("inputPattern") String inputPattern,
            @JsonProperty("outputPattern") String outputPattern) {
        this.inputFormatter = new DecimalFormat(inputPattern);
        this.inputFormatter.setParseBigDecimal(true);
        this.outputFormatter = new DecimalFormat(outputPattern);
    }

    @Override
    public String getValue(String input) throws RowParseException{
        try {
            return outputFormatter.format(inputFormatter.parse(input));
        } catch (ParseException pe) {
            throw new RowParseException(String.format("Unable to parse input %1$s", input));
        }
    }

    public String toString() {
        return new ToStringBuilder(this).toString();
    }
}