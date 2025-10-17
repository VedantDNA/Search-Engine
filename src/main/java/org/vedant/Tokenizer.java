package org.vedant;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

class Tokenizer {

    private final Set<String> stopWords;

    private static final Set<String> DEFAULT_STOP_WORDS = Set.of(
            "a", "an", "and", "are", "as", "at", "be", "by", "for",
            "from", "has", "he", "in", "is", "it", "its", "of",
            "on", "that", "the", "to", "was", "were", "will", "with"
    );

    private static final Pattern PUNCTUATION_PATTERN = Pattern.compile("\\p{Punct}");

    private static final Logger logger = LoggerFactory.getLogger(Tokenizer.class);

    private Tokenizer(Set<String> stopWords) {
        this.stopWords = stopWords.stream()
                .map(String::toLowerCase)
                .collect(Collectors.toSet());
    }

    public static Tokenizer withDefaultStopWords(){
        return new Tokenizer(DEFAULT_STOP_WORDS);
    }

    public static Tokenizer withCustomStopWords(Set<String> stopWords){
        return new Tokenizer(stopWords);
    }

    public List<String> tokenize(String text){
        logger.trace("Starting Tokenization for input text of length: {}", text.length());
        String normalized = Normalizer.normalize(text, Normalizer.Form.NFD).replaceAll("\\p{M}","");
        normalized = normalized.toLowerCase();
        String cleanText = PUNCTUATION_PATTERN.matcher(normalized).replaceAll(" ");
        String[] tokens = cleanText.split("\\s+");

        List<String> result = new ArrayList<>();
        for(String token : tokens){
            if(!token.isBlank() && !stopWords.contains(token)){
                result.add(token);
            }
        }
        logger.trace("Tokenization Complete. {} tokens extracted", result.size());
        return result;
    }
}
