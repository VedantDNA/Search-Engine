package org.vedant;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CorpusBuilder {

    private final File folder;

    private static final Logger logger = LoggerFactory.getLogger(CorpusBuilder.class);

    public CorpusBuilder(String folderPath){
        this.folder = new File(folderPath);
        if(!folder.isDirectory()){
            logger.error("The folder path is not a directory: {}", folderPath);
            throw new IllegalArgumentException("The Folder is not at Directory " + folderPath);
        }
    }

    // CAUTION: acts as a utility method for buildInvertedIndex:
    public Map<String, List<String>> buildCorpus(){
        Map<String, List<String>> corpus = new HashMap<>();
        File[] files = folder.listFiles();
        if(files != null){
            for(File file : files){
                if(!FileParser.isAllowed(file)){
                    logger.warn("Skipping Unsupported File Type: {}",file.getName());
                    continue;
                }
                String lines = FileParser.extractText(file);
                logger.info("Tokenizing content from file: {}", file.getName());
                List<String>tokens = Tokenizer.withDefaultStopWords().tokenize(lines);
                logger.trace("Extracted {} tokens from file: {}",tokens.size(), file.getName());
                List<String> allTokens = new ArrayList<>(tokens);
                corpus.put(file.getName(),new ArrayList<>(allTokens));
            }
        }else {
            logger.warn("No Files found ");
        }
        return corpus;
    }

    // CAUTION: This buildInvertedIndex method calls the buildCorpus method internally:
    public Map<String, Map<String, Integer>> buildInvertedIndex(){
        Map<String , Map<String, Integer>> invertedIndex = new HashMap<>();

        for(Map.Entry<String, List<String>> entry : buildCorpus().entrySet()){
            String fileName = entry.getKey();
            List<String> tokens = entry.getValue();

            for(String token : tokens){
                invertedIndex
                        .computeIfAbsent(token, k -> new HashMap<>())
                        .merge(fileName,1,Integer::sum);
            }
        }
        logger.info("Inverted Index Successfully Created");
        return invertedIndex;
    }
}
