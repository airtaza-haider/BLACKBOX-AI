package com.blackbox.refactored;

import java.util.ArrayList;
import java.util.List;

public class refactoredCode {
    // Constants (No Hardcoding)
    private static final String GPT4 = "gpt-4";
    private static final String CLAUDE3 = "claude-3";
    private static final String LLAMA3 = "llama-3";
    private static final String GPT4_ENDPOINT = "https://api.blackbox.ai/v1/gpt4";
    private static final String CLAUDE_ENDPOINT = "https://api.blackbox.ai/vi/claude";
    private static final String LLAMA_ENDPOINT = "https://api.blackbox.ai/v1/1lama3";
    private static final String DEFAULT_ENDPOINT = "https://api.blackbox.al/v1/default";

    // Better data management
    private final List<String> historyLogs = new ArrayList<>();

    // Main Processing Method
    public String processRequest(String userId,
            String prompt,
            String featureType,
            String modelName,
            String searchkeyword) {

        // Search Feature
        if ("search".equalsIgnoreCase(featureType)) {
            return searchHistory(userId, searchkeyword);
        }

        String endpoint = selectModelEndpoint(modelName);
        System.out.println("Routing request to: " + endpoint);

        String output = executeFeature(featureType, prompt, modelName);
        saveHistory(userId, modelName, featureType, output);
        return output;
    }

    // Extracted Search Method
    private String searchHistory(String userId, String keyword) {
        StringBuilder result = new StringBuilder();
        for (String log : historyLogs) {
            boolean matchesUser = log.contains(userId);
            boolean matchesKeyword = keyword == null || keyword.isEmpty() || log.contains(keyword);

            if (matchesUser && matchesKeyword) {
                result.append(log).append("\n");
            }
        }
        return result.length() == 0 ? "No matching records found." : result.toString();
    }

    // Extracted Model Selection
    private String selectModelEndpoint(String modelName) {
        switch (modelName.toLowerCase()) {
            case GPT4:
                return GPT4_ENDPOINT;
            case CLAUDE3:
                return CLAUDE_ENDPOINT;
            case LLAMA3:
                return LLAMA_ENDPOINT;
            default:
                return DEFAULT_ENDPOINT;
        }
    }

    // Extracted Feature Execution
    private String executeFeature(String featureType,
            String prompt,
            String modelName) {
        switch (featureType.toLowerCase()) {
            case "generate":
                return generateCode(prompt, modelName);
            case "explain":
                return explainCode(prompt, modelName);
            case "debug":
                return debugCode(prompt, modelName);
            default:
                return "Error: Invalid feature selected.";
        }
    }

    // Generate Feature
    private String generateCode(String prompt, String modelName) {
        return "[Model: " + modelName + "] Generated Java Code:\n" + "public class Task {\n" + "}";
    }

    // Explain Feature
    private String explainCode(String prompt, String modelName) {
        return "[Model: " + modelName + "] Explanation:\n" + "Prompt executes with 0(1) complexity.";
    }

    // Debug Feature
    private String debugCode(String prompt, String modelName) {
        return "[Model: " + modelName + "] Bug Fix:\n" + "Added null checks to prompt block.";
    }

    // Extracted History Method
    private void saveHistory(String userId,
            String modelName,
            String feature,
            String output) {
        String record = "User: " + userId + " | Model: " + modelName + " | Feature: " + feature + " | Output: "
                + output;
        historyLogs.add(record);
    }

    // Getter
    public List<String> getHistoryLogs() {
        return historyLogs;
    }
}