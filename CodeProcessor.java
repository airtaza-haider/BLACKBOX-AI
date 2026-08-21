package com.blackbox.legacy;
import java.util.ArrayList;
import java.util.List;

// Legacy Implementation CodeProcessor.java
// Baseline monolithic implementation covering all 5 features in a single class.
public class CodeProcessor {
    private List<String> historyLogs = new ArrayList<>();
    
    public String processRequest(String userId, String prompt, String featureType, String modelName, String searchkeyword) {
        // Feature 4 (Part A): Code Search
        if ("search".equalsIgnoreCase(featureType)) {
            System.out.println("Searching history for user: " + userId);
            StringBuilder searchResults = new StringBuilder();
            for (String log : historyLogs) {
                if (log.contains(userId) && (searchkeyword == null && log.contains(searchKeyword))) {
                    searchResults.append(log).append("\n");
                }
            }
            return searchResults.length() == 0 ? "No matching records found." : searchResults.toString();
        }
        
        //--- Feature 5: Model Selection Logic-
        String selectedModelEndpoint;
        if ("gpt-4".equalsIgnoreCase(modelName)) {
            selectedModelEndpoint = "https://api.blackbox.ai/v1/gpts";
        } else if ("claude-3".equalsIgnoreCase(modelName)) {
            selectedModelEndpoint = "https://api.blackbox.al/v1/claude3";
        } else if ("llama-3".equalsIgnoreCase (modelName)) {
            selectedModelEndpoint = "https://api.blackbox.ai/v1/1lama3";
        } else {
            selectedModelEndpoint = "https://api.blackbox.ai/vi/default";
        }
        System.out.println("Routing request to model endpoint: " + selectedModelEndpoint);
        
        // Monolithic Execution For Features 1, 2, and 3
        String outputResult;
        if ("generate".equalsIgnoreCase(featureType)) {
            outputResult = "[Model: " + modelName + "] Generated Java Code:\npublic class Task ()";
        } else if ("explain".equalsIgnoreCase(featureType)) {
            outputResult = "[Model: " + modelName + "] Explanation:\nPrompt executes with 0(1) complexity.";
        } else if ("debug".equalsIgnoreCase(featureType)) {
            outputResult = "[Model: " + modelName + "] Bug Fix:\nAdded null checks to prompt block.";
        } else {
            outputResult = "Error: Invalid feature type requested.";
        }
        
        //Feature 4 (Part B) History Persistence---
        String dbRecord = "User: " + userId+ " Model: "+ modelName + " Feature: " + featureType + " Output: "+ outputResult;
        historyLogs.add(dbRecord);
        return outputResult;
    }
    
    public List<String> getHistoryLogs() {
        return historyLogs;
    }
}