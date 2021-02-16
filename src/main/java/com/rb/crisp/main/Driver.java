package com.rb.crisp.main;

import com.rb.crisp.exception.FatalException;
import com.rb.crisp.model.Config;
import org.apache.commons.cli.*;

import java.nio.file.Path;
import java.nio.file.Paths;

public class Driver {

    public static void main(String args[]) {
        Options options = createCLIOptions();
        CommandLine line = null;
        try {
            line = new DefaultParser().parse(options, args);
            printHelpIfRequested(line, options);
        } catch (Exception pe) {
            System.err.println("Failure : " + pe.getMessage());
            printHelp(options, 1);
        }

        try {
            Config configuration = Config.create(line.getOptionValue("c"));

            Path inputCsvPath = Paths.get(line.getOptionValue("i"));
            Path outputCsvPath = Paths.get(line.getOptionValue("o"));
            if (outputCsvPath.toFile().exists()) {
                throw new FatalException(String.format("Output filename exists (%1$s)", outputCsvPath));
            }
            Transformer transformer = new Transformer(configuration, inputCsvPath, outputCsvPath);
            if (isVerboseLoggingRequested(line)) {
                transformer.setVerbose();
            }
            transformer.transform();
        } catch (Exception e) {
            System.err.println(e.getMessage());
            if (isVerboseLoggingRequested(line)) {
                e.printStackTrace();
            }
            System.exit(1);
        }
        System.out.println("Transformation successful");
    }


    private static boolean isVerboseLoggingRequested(CommandLine line) {
        return line.hasOption("v");
    }

    private static void printHelpIfRequested(CommandLine line, Options options) {
        if (line.hasOption("h")) {
            printHelp(options, 0);
        }
    }

    private static void printHelp(Options options, int exitStatus) {
        HelpFormatter helpFormatter = new HelpFormatter();
        helpFormatter.printHelp("java Driver", options);
        System.exit(exitStatus);
    }

    private static Options createCLIOptions() {
        Options options = new Options();
        Option inputCsv = new Option("i", "inputCsv", true, "CSV to transform");
        inputCsv.setRequired(true);

        Option outputCsv = new Option("o", "outputCsvName", true, "Output file name");
        outputCsv.setRequired(true);

        Option configFile = new Option("c", "config", true, "Configuration file name");
        configFile.setRequired(true);

        Option verbose = new Option("v", "verbose", false, "Verbose error logging");

        Option help = new Option("h", "help", false, "print usage information");

        options.addOption(inputCsv);
        options.addOption(outputCsv);
        options.addOption(configFile);
        options.addOption(verbose);
        options.addOption(help);
        return options;
    }
}