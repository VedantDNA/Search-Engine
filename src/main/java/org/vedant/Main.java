package org.vedant;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String command = args[0];

        switch (command){
            case "build" -> {
                String folderPath;
                if(args.length >= 2){
                    folderPath = args[1];
                }else {
                    Scanner scanner = new Scanner(System.in);
                    System.out.println("Enter Folder Path: ");
                    folderPath = scanner.nextLine().trim();
                    scanner.close();
                }
                CorpusBuilder builder = new CorpusBuilder(folderPath);
                Map<String,Map<String,Integer>> invertedIndex = builder.buildInvertedIndex();
                JsonWriter.writeIndexToFile(invertedIndex,"src/main/resources/invertedIndex.json");
            }

            case "search" -> {
                if(args.length < 2){
                    System.out.println("Usage: java Main search <query>");
                    return;
                }

                String query = String.join(" ", Arrays.copyOfRange(args,1, args.length));
                Map<String, Map<String,Integer>> loadInvertedIndex = JsonReader.readIndex("src/main/resources/invertedIndex.json");
                SearchEngine search = new SearchEngine(loadInvertedIndex);
                List<String> results = search.searchQuery(query);
                if(!results.isEmpty()){
                    for(String file : results){
                        System.out.println("=--==--==--==--==--==--==--==--=");
                        System.out.println("Match: " + file);
                        System.out.println("=--==--==--==--==--==--==--==--=");
                    }
                }else {
                    System.out.println("=--==--==--==--==--==--==--==--=");
                    System.out.println("Match Not Found");
                    System.out.println("=--==--==--==--==--==--==--==--=");
                }

            }
            default -> {
                System.out.println("Invalid Request");
            }
        }
    }
}