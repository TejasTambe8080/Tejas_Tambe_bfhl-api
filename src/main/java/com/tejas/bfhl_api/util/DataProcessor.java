package com.tejas.bfhl_api.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;
import java.util.stream.Collectors;

public class DataProcessor {
    
    private static final Logger logger = LoggerFactory.getLogger(DataProcessor.class);
    
    public static ProcessedResult processData(List<String> data) {
        logger.debug("Processing {} elements", data.size());
        
        List<Double> numbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        Map<Character, Integer> alphabetFrequency = new HashMap<>();
        int vowelCount = 0;
        
        for (String item : data) {
            if (ValidationUtils.isNumeric(item)) {
                try {
                    double number = Double.parseDouble(item);
                    numbers.add(number);
                } catch (NumberFormatException e) {
                    logger.warn("Failed to parse number: {}", item);
                }
            } else if (ValidationUtils.isAlphabetic(item)) {
                alphabets.add(item);
                for (char c : item.toCharArray()) {
                    if (Character.isLetter(c)) {
                        alphabetFrequency.merge(Character.toUpperCase(c), 1, Integer::sum);
                        if (ValidationUtils.isVowel(c)) {
                            vowelCount++;
                        }
                    }
                }
            } else if (ValidationUtils.isAlphanumeric(item)) {
                // Extract alphabets and numbers from alphanumeric
                StringBuilder alphabeticPart = new StringBuilder();
                StringBuilder numericPart = new StringBuilder();
                
                for (char c : item.toCharArray()) {
                    if (Character.isLetter(c)) {
                        alphabeticPart.append(c);
                    } else if (Character.isDigit(c)) {
                        numericPart.append(c);
                    }
                }
                
                if (alphabeticPart.length() > 0) {
                    alphabets.add(alphabeticPart.toString());
                    for (char c : alphabeticPart.toString().toCharArray()) {
                        alphabetFrequency.merge(Character.toUpperCase(c), 1, Integer::sum);
                        if (ValidationUtils.isVowel(c)) {
                            vowelCount++;
                        }
                    }
                }
                
                if (numericPart.length() > 0) {
                    try {
                        double number = Double.parseDouble(numericPart.toString());
                        numbers.add(number);
                    } catch (NumberFormatException e) {
                        logger.warn("Failed to parse numeric part: {}", numericPart);
                    }
                }
            } else {
                // Treat as special character
                specialCharacters.add(item);
            }
        }
        
        // Process numbers
        List<Double> oddNumbers = numbers.stream()
                .filter(n -> n % 2 != 0)
                .collect(Collectors.toList());
        
        List<Double> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        
        List<Double> sortedNumbers = numbers.stream()
                .sorted()
                .collect(Collectors.toList());
        
        double sum = numbers.stream().mapToDouble(Double::doubleValue).sum();
        double largestNumber = numbers.stream().max(Double::compareTo).orElse(0.0);
        double smallestNumber = numbers.stream().min(Double::compareTo).orElse(0.0);
        
        // Process alphabets
        String longestAlphabetic = alphabets.stream()
                .max(Comparator.comparingInt(String::length))
                .orElse("");
        
        String shortestAlphabetic = alphabets.stream()
                .min(Comparator.comparingInt(String::length))
                .orElse("");
        
        ProcessedResult result = new ProcessedResult(
                oddNumbers,
                evenNumbers,
                alphabets,
                specialCharacters,
                sum,
                largestNumber,
                smallestNumber,
                alphabets.size(),
                numbers.size(),
                specialCharacters.size(),
                alphabetFrequency,
                sortedNumbers,
                vowelCount,
                longestAlphabetic,
                shortestAlphabetic
        );
        
        logger.debug("Processing complete. Numbers: {}, Alphabets: {}, Special: {}", 
                numbers.size(), alphabets.size(), specialCharacters.size());
        
        return result;
    }
    
    public static class ProcessedResult {
        private final List<Double> oddNumbers;
        private final List<Double> evenNumbers;
        private final List<String> alphabets;
        private final List<String> specialCharacters;
        private final double sum;
        private final double largestNumber;
        private final double smallestNumber;
        private final int alphabetCount;
        private final int numberCount;
        private final int specialCharacterCount;
        private final Map<Character, Integer> alphabetFrequency;
        private final List<Double> sortedNumbers;
        private final int vowelCount;
        private final String longestAlphabeticValue;
        private final String shortestAlphabeticValue;
        
        public ProcessedResult(List<Double> oddNumbers, List<Double> evenNumbers, 
                               List<String> alphabets, List<String> specialCharacters,
                               double sum, double largestNumber, double smallestNumber,
                               int alphabetCount, int numberCount, int specialCharacterCount,
                               Map<Character, Integer> alphabetFrequency, List<Double> sortedNumbers,
                               int vowelCount, String longestAlphabeticValue, String shortestAlphabeticValue) {
            this.oddNumbers = oddNumbers;
            this.evenNumbers = evenNumbers;
            this.alphabets = alphabets;
            this.specialCharacters = specialCharacters;
            this.sum = sum;
            this.largestNumber = largestNumber;
            this.smallestNumber = smallestNumber;
            this.alphabetCount = alphabetCount;
            this.numberCount = numberCount;
            this.specialCharacterCount = specialCharacterCount;
            this.alphabetFrequency = alphabetFrequency;
            this.sortedNumbers = sortedNumbers;
            this.vowelCount = vowelCount;
            this.longestAlphabeticValue = longestAlphabeticValue;
            this.shortestAlphabeticValue = shortestAlphabeticValue;
        }
        
        // Getters
        public List<Double> getOddNumbers() { return oddNumbers; }
        public List<Double> getEvenNumbers() { return evenNumbers; }
        public List<String> getAlphabets() { return alphabets; }
        public List<String> getSpecialCharacters() { return specialCharacters; }
        public double getSum() { return sum; }
        public double getLargestNumber() { return largestNumber; }
        public double getSmallestNumber() { return smallestNumber; }
        public int getAlphabetCount() { return alphabetCount; }
        public int getNumberCount() { return numberCount; }
        public int getSpecialCharacterCount() { return specialCharacterCount; }
        public Map<Character, Integer> getAlphabetFrequency() { return alphabetFrequency; }
        public List<Double> getSortedNumbers() { return sortedNumbers; }
        public int getVowelCount() { return vowelCount; }
        public String getLongestAlphabeticValue() { return longestAlphabeticValue; }
        public String getShortestAlphabeticValue() { return shortestAlphabeticValue; }
    }
}