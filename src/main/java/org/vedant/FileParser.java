package org.vedant;

import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.util.Set;

public class FileParser {

    private FileParser(){}

    private static final Tika tika = new Tika();

    private static final Set<String> ALLOWED_EXTENSION = Set.of("txt","pdf","docx","doc");

    private static final Logger logger = LoggerFactory.getLogger(FileParser.class);

    public static String extractText(File file){
        try {
            return tika.parseToString(file);
        } catch (TikaException | IOException e) {
            System.err.println("Failed to Parse file: " + file.getName());
            logger.error("Failed to Parse file: {}", file.getName());
            return "";
        }
    }

    static boolean isAllowed(File file){
        String fileName = file.getName().toLowerCase();
        int dotIndex = fileName.lastIndexOf('.');
        if(dotIndex == -1 || dotIndex == fileName.length() - 1){
            return false;
        }
        String ext = fileName.substring(dotIndex + 1);
        return ALLOWED_EXTENSION.contains(ext);
    }
}
