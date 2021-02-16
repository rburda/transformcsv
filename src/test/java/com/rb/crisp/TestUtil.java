package com.rb.crisp;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.rb.crisp.model.Config;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class TestUtil {

    private static ObjectMapper mapper = new ObjectMapper();
    static {
        mapper.configure(SerializationFeature.INDENT_OUTPUT, true);
    }

    public static Config createConfig(String path) throws Exception {
        return mapper.readValue(getFile("./sampleConfig.json"), Config.class);
    }

    public static Path createTempFile() throws Exception {
        return Files.createTempFile(Paths.get(ClassLoader.getSystemResource("./").toURI()), "sampleDataOut", "csv");
    }

    public static String getFile(String path) throws Exception {
        Path pathToFile = Paths.get(ClassLoader.getSystemResource(path).toURI());
        return new String(Files.readAllBytes(pathToFile));
    }

    public static boolean isEqual(Path a, String compareFileName) throws Exception {
        File fa = new File(a.toUri());
        File fb = new File(Paths.get(ClassLoader.getSystemResource(compareFileName).toURI()).toUri());
        boolean isSame = FileUtils.contentEquals(fa, fb);
        if (!isSame) {
            System.out.println("Files are diff");
            System.out.println("File 1 == \n" + FileUtils.readFileToString(fa));
            System.out.println("File 2 == \n" + FileUtils.readFileToString(fb));
        }
        return isSame;
    }
}