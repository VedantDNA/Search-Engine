package org.vedant;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

public class JsonWriter {

    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    private static final Logger logger = LoggerFactory.getLogger(JsonWriter.class);

    private JsonWriter(){}

    public static void writeIndexToFile(Map<String, Map<String, Integer>> invertedIndex, String filePath){
        try(FileWriter writer = new FileWriter(filePath)) {
            gson.toJson(invertedIndex,writer);
            logger.trace("Inverted Index written to {}",filePath);
        }catch (IOException e){
            logger.warn("Failed to write inverted index to file: {}", filePath, e);
        }
    }
}
