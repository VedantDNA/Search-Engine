package org.vedant;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SearchEngine {

    private final Map<String , Map<String, Integer>> invertedIndex;

    public SearchEngine(Map<String, Map<String,Integer>> invertedIndex){
        this.invertedIndex = invertedIndex;
    }

    private static final Logger logger = LoggerFactory.getLogger(SearchEngine.class);

    public List<String> searchQuery(String query){
        query = query.toLowerCase();
        logger.trace("Executing Search Query: {}", query);
        List<String> tokens = Tokenizer.withDefaultStopWords().tokenize(query);
        Map<String, Integer> scores = new HashMap<>();

        for(String token : tokens){
            Map<String,Integer> fileFreq = invertedIndex.get(token);
            if(fileFreq != null){
                for(Map.Entry<String,Integer>entry : fileFreq.entrySet()){
                    String fileName = entry.getKey();
                    int freq = entry.getValue();

                    scores.put(fileName, scores.getOrDefault(fileName,0) + freq);
                }
            }
        }
        List<String> rankedResult = new ArrayList<>(scores.keySet());
        rankedResult.sort((String f1, String f2) -> scores.get(f2).compareTo(scores.get(f1)));

        if(rankedResult.isEmpty()){
            logger.trace("Search query returned no results");
        }
        return rankedResult;
    }
}
