package com.rb.crisp.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.rb.crisp.exception.FatalException;
import org.apache.commons.lang3.builder.ReflectionToStringBuilder;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public final class Config {

    private static final ObjectMapper mapper;
    static {
        mapper = new ObjectMapper();
        mapper.configure(SerializationFeature.INDENT_OUTPUT, true);
    }

    public static Config create(String fileName) throws FatalException {
        try {
            String jsonConfig = new String(Files.readAllBytes(Paths.get(fileName)));
            return mapper.readValue(jsonConfig, Config.class);
        } catch (Exception e) {
            throw new FatalException(String.format("Unable to load configuration (%1$s)", fileName), e);
        }
    }

    private List<Column> columns;

    @JsonCreator
    public Config(@JsonProperty("columns") List<Column> columns) {
        this.columns = columns;
    }

    public List<Column> getColumns() {
        return columns;
    }

    public List<String> getColumnNames() {
        List<String> names = new ArrayList<>();
        for (Column c: columns) {
            names.add(c.getName());
        }
        return names;
    }

    public List<String> getRequiredInputColumns() {
        List<String> names = new ArrayList<>();
        for (Column c: columns) {
            names.addAll(c.getRequiredInputColumns());
        }
        return names;
    }

    @Override
    public String toString() {
        return new ReflectionToStringBuilder(this).toString();

    }
}