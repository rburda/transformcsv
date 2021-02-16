package com.rb.crisp.main;

import com.opencsv.CSVIterator;
import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvValidationException;
import com.rb.crisp.exception.FatalException;
import com.rb.crisp.exception.RowParseException;
import com.rb.crisp.model.Column;
import com.rb.crisp.model.Config;

import java.io.*;
import java.nio.file.Path;
import java.util.*;

public final class Transformer {

    private Config configuration;
    private CSVIterator iterator;
    private CSVWriter writer;
    private String[] inputHeaders;
    private boolean verboseLogging;

    public Transformer(Config configuration, Path inputCsvPath, Path outputCsvPath) throws FatalException {
        try {
            this.configuration = configuration;
            iterator = new CSVIterator(new CSVReader(new FileReader(new File(inputCsvPath.toUri()))));
        } catch (IOException fnfe) {
            throw new FatalException("Unable to find input csv", fnfe);
        } catch (CsvValidationException cve) {
            throw new FatalException("Unable to parse input csv", cve);
        }

        try {
            writer = new CSVWriter(new BufferedWriter(new FileWriter(new File(outputCsvPath.toUri()))));
            writer.writeNext(createOutputHeaders());
            writer.flush();
        } catch (IOException ioe) {
            throw new FatalException("Invalid output file location", ioe);
        }

        try {
            inputHeaders = iterator.next();
            validateInputHeaders();
        } catch (FatalException fe) {
            throw fe;
        } catch (Exception e) {
            throw new FatalException("Unable to parse input headers", e);
        }
    }

    public void setVerbose() {
        verboseLogging = true;
    }

    public void transform() {
        List<Column> columns = configuration.getColumns();
        while (iterator.hasNext()) {
            String[] rowVals = iterator.next();
            try {
                validateRow(rowVals);
                String[] output = new String[columns.size()];
                for (int i=0; i < columns.size(); i++) {
                    output[i] = columns.get(i).getValue(createRawRowMap(rowVals));
                }
                writer.writeNext(output);
                writer.flush();
            } catch (RowParseException rpe) {
                System.err.println(
                        String.format("INVALID ROW: Reason '%1$s'; Row Input %2$s", rpe.getMessage(), Arrays.asList(rowVals)));
                if (verboseLogging) {
                    rpe.printStackTrace();
                }
            } catch (Exception e) {
                System.err.println("Unable to write row: " + e.getMessage());
                if (verboseLogging) {
                    e.printStackTrace();;
                }
            }
        }
    }

    private void validateInputHeaders() throws FatalException {
        Set<String> inputCols = new HashSet<>();
        inputCols.addAll(Arrays.asList(inputHeaders));

        for (String c: configuration.getRequiredInputColumns()) {
            if (!inputCols.contains(c)) {
                throw new FatalException(
                        String.format("Unable to find required column [%1$s] in input columns [%2$s]",c, inputCols)
                );
            }
        }
    }

    private String[] createOutputHeaders() {
        List<String> columnNames = configuration.getColumnNames();
        String[] headers = new String[columnNames.size()];
        for (int i=0; i < headers.length; i++) {
            headers[i] = columnNames.get(i);
        }
        return headers;
    }

    private Map<String, String> createRawRowMap(String[] rowVals) throws RowParseException {
        Map<String, String> rowMap = new HashMap<>();
        for (int i = 0; i < inputHeaders.length; i++) {
            rowMap.put(inputHeaders[i], rowVals[i]);
        }
        return rowMap;
    }

    private void validateRow(String[] rowVals) throws RowParseException{
        if (rowVals.length != inputHeaders.length) {
            throw new RowParseException(
                    String.format("Invalid number of cols: %1$s (%2$s) - [%3$s]", rowVals.length, inputHeaders.length, rowVals));
        }
    }
}
