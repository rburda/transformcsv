package com.rb.crisp.main;

import com.rb.crisp.exception.FatalException;
import com.rb.crisp.model.Config;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.nio.file.Paths;

import static com.rb.crisp.TestUtil.*;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TransformerTest {

    @Test
    public void testTransform_happy_path() throws Exception {
        Config config = createConfig("./sampleConfig.json");
        Path tempFile = createTempFile();

        Transformer transformer = new Transformer(
                config,
                Paths.get(ClassLoader.getSystemResource("transform_happypath_input.csv").toURI()),
                tempFile);
        transformer.transform();

        assertTrue(isEqual(tempFile, "transform_happypath_output.csv"));
    }

    @Test
    public void testTransform_extra_columns() throws Exception {
        Config config = createConfig("./sampleConfig.json");
        Path tempFile = createTempFile();

        Transformer transformer = new Transformer(
                config,
                Paths.get(ClassLoader.getSystemResource("transform_extracolumn_input.csv").toURI()),
                tempFile);
        transformer.transform();

        assertTrue(isEqual(tempFile, "transform_extracolumn_output.csv"));
    }

    @Test
    public void testTransformBadRow_nonnumeric_in_numeric_column() throws Exception {
        Config config = createConfig("./sampleConfig.json");
        Path tempFile = createTempFile();

        Transformer transformer = new Transformer(
                config,
                Paths.get(ClassLoader.getSystemResource("transform_nonnumeric_in_numeric_column_input.csv").toURI()),
                tempFile);
        transformer.transform();

        assertTrue(isEqual(tempFile, "transform_nonnumeric_in_numeric_column_output.csv"));
    }

    @Test
    public void testTransformBadRow_nondate_in_date_column() throws Exception {
        Config config = createConfig("./sampleConfig.json");
        Path tempFile = createTempFile();

        Transformer transformer = new Transformer(
                config,
                Paths.get(ClassLoader.getSystemResource("transform_invalid_date_col_input.csv").toURI()),
                tempFile);
        transformer.transform();

        assertTrue(isEqual(tempFile, "transform_invalid_date_col_output.csv"));
    }


    @Test
    public void testTransform_config_requests_nonexistent_input_column() throws Exception {
        Config config = createConfig("./sampleConfig.json");
        Path tempFile = createTempFile();

        FatalException fe = null;
        try {
            new Transformer(
                    config,
                    Paths.get(ClassLoader.getSystemResource("transform_nonexistent_input_column.csv").toURI()),
                    tempFile);
        } catch (FatalException e) {
            fe = e;
        }
        assertNotNull(fe);
        assertTrue(fe.getMessage().contains("Count"));
    }
    @Test
    public void testTransform_missing_column_in_row_input() throws Exception {
        Config config = createConfig("./sampleConfig.json");
        Path tempFile = createTempFile();

        Transformer transformer = new Transformer(
                config,
                Paths.get(ClassLoader.getSystemResource("transform_missing_column_in_row_input.csv").toURI()),
                tempFile);
        transformer.transform();

        assertTrue(isEqual(tempFile, "transform_missing_column_in_row_output.csv"));
    }
}