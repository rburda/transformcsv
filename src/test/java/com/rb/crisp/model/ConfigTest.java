package com.rb.crisp.model;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.junit.jupiter.api.Test;

import static com.rb.crisp.TestUtil.getFile;


public class ConfigTest {

    @Test
    public void testLoadConfig() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(SerializationFeature.INDENT_OUTPUT, true);

        Config config = mapper.readValue(getFile("./sampleConfig.json"), Config.class);

        System.out.println("model == " + config);
    }
}