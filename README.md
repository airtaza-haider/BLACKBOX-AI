# Blackbox AI - AI-Powered Coding Assistant

## Overview
This repository contains a Java-based simulation of an AI-powered coding assistant[cite: 1]. It was developed to demonstrate the evolution of a software project from a legacy, monolithic design to a clean, refactored, and maintainable architecture using standard software construction and development practices[cite: 1].

## Features
The system simulates the core functionalities of an AI assistant:
* **AI Code Generation:** Generates multi-language code snippets based on natural language prompts[cite: 1].
* **Code Explanation:** Explains selected blocks of code line-by-line for learners and developers[cite: 1].
* **Automated Bug Detection & Fixing:** Scans submitted code for logic or syntax errors and suggests fixes[cite: 1].
* **Code Search & History:** Allows users to save, edit, search, and export previous AI interactions[cite: 1].
* **Model Selection:** Allows the user to change the AI model (e.g., GPT-4, Claude-3, Llama-3) for customized responses[cite: 1].

## Repository Structure
The code is divided into three distinct evolutionary stages[cite: 1]:

1. **`CodeProcessor.java` (Legacy Code):** 
   A baseline, monolithic implementation where all five features (generation, explanation, debugging, model selection, and history management) are tightly coupled within a single class[cite: 1]. This version violates the Single Responsibility Principle (SRP) and contains hardcoded values[cite: 1].
   
2. **`refactoredCode.java` (Refactored Code):** 
   An improved version that applies "Extract Method" and modularization[cite: 1]. It separates the long processing chains into smaller, maintainable methods (e.g., `searchHistory()`, `selectModelEndpoint()`, `executeFeature()`) and externalizes hardcoded API endpoints into constants[cite: 1].

3. **`expHandling.java` (Robust Refactored Code):** 
   The final iteration that introduces input validation and rigorous exception handling (`try-catch` blocks, `IllegalArgumentException`, `UnsupportedOperationException`) to improve application reliability and prevent runtime failures[cite: 1].

## Refactoring & Code Smells Addressed
The original codebase suffered from several code smells, which were addressed through specific refactoring solutions:
* **Monolithic Class & Long Methods:** Addressed via *Extract Method* and modular service separation[cite: 1].
* **Hardcoded Values:** Externalized into configurable constants[cite: 1].
* **Poor Data Management:** Improved structured handling of the in-memory history logs[cite: 1].
* **Lack of Validation:** Addressed by integrating a dedicated `validateRequest` method to check for null or empty inputs[cite: 1].

## Software Configuration Management (SCM)
This project also highlights standard SCM activities during its development cycle, including:
* **Baseline Creation:** Saving the legacy implementation before refactoring[cite: 1].
* **Branch Management:** Using isolated branches for refactoring tasks to protect the main stable version[cite: 1].
* **Code Review & Testing:** Ensuring functional behavior remains consistent post-refactoring while improving code readability[cite: 1].
