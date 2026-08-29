# Blackbox AI - AI-Powered Coding Assistant

## Overview
This repository contains a Java-based simulation of an AI-powered coding assistant. It was developed to demonstrate the evolution of a software project from a legacy, monolithic design to a clean, refactored, and maintainable architecture using standard software construction and development practices

## Features
The system simulates the core functionalities of an AI assistant:
* **AI Code Generation:** Generates multi-language code snippets based on natural language prompts.
* **Code Explanation:** Explains selected blocks of code line-by-line for learners and developers.
* **Automated Bug Detection & Fixing:** Scans submitted code for logic or syntax errors and suggests fixes.
* **Code Search & History:** Allows users to save, edit, search, and export previous AI interactions.
* **Model Selection:** Allows the user to change the AI model (e.g., GPT-4, Claude-3, Llama-3) for customized responses.

## Repository Structure
The code is divided into three distinct evolutionary stages:

1. **`CodeProcessor.java` (Legacy Code):** 
   A baseline, monolithic implementation where all five features (generation, explanation, debugging, model selection, and history management) are tightly coupled within a single class. This version violates the Single Responsibility Principle (SRP) and contains hardcoded values.
   
2. **`refactoredCode.java` (Refactored Code):** 
   An improved version that applies "Extract Method" and modularization. It separates the long processing chains into smaller, maintainable methods (e.g., `searchHistory()`, `selectModelEndpoint()`, `executeFeature()`) and externalizes hardcoded API endpoints into constants.

3. **`expHandling.java` (Robust Refactored Code):** 
   The final iteration that introduces input validation and rigorous exception handling (`try-catch` blocks, `IllegalArgumentException`, `UnsupportedOperationException`) to improve application reliability and prevent runtime failures.

## Refactoring & Code Smells Addressed
The original codebase suffered from several code smells, which were addressed through specific refactoring solutions:
* **Monolithic Class & Long Methods:** Addressed via *Extract Method* and modular service separation.
* **Hardcoded Values:** Externalized into configurable constants.
* **Poor Data Management:** Improved structured handling of the in-memory history logs.
* **Lack of Validation:** Addressed by integrating a dedicated `validateRequest` method to check for null or empty inputs.

## Software Configuration Management (SCM)
This project also highlights standard SCM activities during its development cycle, including:
* **Baseline Creation:** Saving the legacy implementation before refactoring[cite: 1].
* **Branch Management:** Using isolated branches for refactoring tasks to protect the main stable version[cite: 1].
* **Code Review & Testing:** Ensuring functional behavior remains consistent post-refactoring while improving code readability[cite: 1].
