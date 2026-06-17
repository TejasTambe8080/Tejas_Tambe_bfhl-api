package com.tejas.bfhl_api.dto;

import java.util.List;
import java.util.Map;

public class BfhlResponse {
    private boolean is_success;
    private String request_id;
    private List<Double> odd_numbers;
    private List<Double> even_numbers;
    private List<String> alphabets;
    private List<String> special_characters;
    private double sum;
    private double largest_number;
    private double smallest_number;
    private int alphabet_count;
    private int number_count;
    private int special_character_count;
    private boolean contains_duplicates;
    private long processing_time_ms;
    private Map<Character, Integer> alphabet_frequency;
    private int unique_element_count;
    private List<Double> sorted_numbers;
    private int vowel_count;
    private String longest_alphabetic_value;
    private String shortest_alphabetic_value;
    private Summary summary;
    
    // Getters and Setters
    public boolean isIs_success() {
        return is_success;
    }
    
    public void setIs_success(boolean is_success) {
        this.is_success = is_success;
    }
    
    public String getRequest_id() {
        return request_id;
    }
    
    public void setRequest_id(String request_id) {
        this.request_id = request_id;
    }
    
    public List<Double> getOdd_numbers() {
        return odd_numbers;
    }
    
    public void setOdd_numbers(List<Double> odd_numbers) {
        this.odd_numbers = odd_numbers;
    }
    
    public List<Double> getEven_numbers() {
        return even_numbers;
    }
    
    public void setEven_numbers(List<Double> even_numbers) {
        this.even_numbers = even_numbers;
    }
    
    public List<String> getAlphabets() {
        return alphabets;
    }
    
    public void setAlphabets(List<String> alphabets) {
        this.alphabets = alphabets;
    }
    
    public List<String> getSpecial_characters() {
        return special_characters;
    }
    
    public void setSpecial_characters(List<String> special_characters) {
        this.special_characters = special_characters;
    }
    
    public double getSum() {
        return sum;
    }
    
    public void setSum(double sum) {
        this.sum = sum;
    }
    
    public double getLargest_number() {
        return largest_number;
    }
    
    public void setLargest_number(double largest_number) {
        this.largest_number = largest_number;
    }
    
    public double getSmallest_number() {
        return smallest_number;
    }
    
    public void setSmallest_number(double smallest_number) {
        this.smallest_number = smallest_number;
    }
    
    public int getAlphabet_count() {
        return alphabet_count;
    }
    
    public void setAlphabet_count(int alphabet_count) {
        this.alphabet_count = alphabet_count;
    }
    
    public int getNumber_count() {
        return number_count;
    }
    
    public void setNumber_count(int number_count) {
        this.number_count = number_count;
    }
    
    public int getSpecial_character_count() {
        return special_character_count;
    }
    
    public void setSpecial_character_count(int special_character_count) {
        this.special_character_count = special_character_count;
    }
    
    public boolean isContains_duplicates() {
        return contains_duplicates;
    }
    
    public void setContains_duplicates(boolean contains_duplicates) {
        this.contains_duplicates = contains_duplicates;
    }
    
    public long getProcessing_time_ms() {
        return processing_time_ms;
    }
    
    public void setProcessing_time_ms(long processing_time_ms) {
        this.processing_time_ms = processing_time_ms;
    }
    
    public Map<Character, Integer> getAlphabet_frequency() {
        return alphabet_frequency;
    }
    
    public void setAlphabet_frequency(Map<Character, Integer> alphabet_frequency) {
        this.alphabet_frequency = alphabet_frequency;
    }
    
    public int getUnique_element_count() {
        return unique_element_count;
    }
    
    public void setUnique_element_count(int unique_element_count) {
        this.unique_element_count = unique_element_count;
    }
    
    public List<Double> getSorted_numbers() {
        return sorted_numbers;
    }
    
    public void setSorted_numbers(List<Double> sorted_numbers) {
        this.sorted_numbers = sorted_numbers;
    }
    
    public int getVowel_count() {
        return vowel_count;
    }
    
    public void setVowel_count(int vowel_count) {
        this.vowel_count = vowel_count;
    }
    
    public String getLongest_alphabetic_value() {
        return longest_alphabetic_value;
    }
    
    public void setLongest_alphabetic_value(String longest_alphabetic_value) {
        this.longest_alphabetic_value = longest_alphabetic_value;
    }
    
    public String getShortest_alphabetic_value() {
        return shortest_alphabetic_value;
    }
    
    public void setShortest_alphabetic_value(String shortest_alphabetic_value) {
        this.shortest_alphabetic_value = shortest_alphabetic_value;
    }
    
    public Summary getSummary() {
        return summary;
    }
    
    public void setSummary(Summary summary) {
        this.summary = summary;
    }
    
    // Builder pattern for convenience
    public static class Builder {
        private BfhlResponse response;
        
        public Builder() {
            this.response = new BfhlResponse();
        }
        
        public Builder is_success(boolean is_success) {
            response.is_success = is_success;
            return this;
        }
        
        public Builder request_id(String request_id) {
            response.request_id = request_id;
            return this;
        }
        
        public Builder odd_numbers(List<Double> odd_numbers) {
            response.odd_numbers = odd_numbers;
            return this;
        }
        
        public Builder even_numbers(List<Double> even_numbers) {
            response.even_numbers = even_numbers;
            return this;
        }
        
        public Builder alphabets(List<String> alphabets) {
            response.alphabets = alphabets;
            return this;
        }
        
        public Builder special_characters(List<String> special_characters) {
            response.special_characters = special_characters;
            return this;
        }
        
        public Builder sum(double sum) {
            response.sum = sum;
            return this;
        }
        
        public Builder largest_number(double largest_number) {
            response.largest_number = largest_number;
            return this;
        }
        
        public Builder smallest_number(double smallest_number) {
            response.smallest_number = smallest_number;
            return this;
        }
        
        public Builder alphabet_count(int alphabet_count) {
            response.alphabet_count = alphabet_count;
            return this;
        }
        
        public Builder number_count(int number_count) {
            response.number_count = number_count;
            return this;
        }
        
        public Builder special_character_count(int special_character_count) {
            response.special_character_count = special_character_count;
            return this;
        }
        
        public Builder contains_duplicates(boolean contains_duplicates) {
            response.contains_duplicates = contains_duplicates;
            return this;
        }
        
        public Builder processing_time_ms(long processing_time_ms) {
            response.processing_time_ms = processing_time_ms;
            return this;
        }
        
        public Builder alphabet_frequency(Map<Character, Integer> alphabet_frequency) {
            response.alphabet_frequency = alphabet_frequency;
            return this;
        }
        
        public Builder unique_element_count(int unique_element_count) {
            response.unique_element_count = unique_element_count;
            return this;
        }
        
        public Builder sorted_numbers(List<Double> sorted_numbers) {
            response.sorted_numbers = sorted_numbers;
            return this;
        }
        
        public Builder vowel_count(int vowel_count) {
            response.vowel_count = vowel_count;
            return this;
        }
        
        public Builder longest_alphabetic_value(String longest_alphabetic_value) {
            response.longest_alphabetic_value = longest_alphabetic_value;
            return this;
        }
        
        public Builder shortest_alphabetic_value(String shortest_alphabetic_value) {
            response.shortest_alphabetic_value = shortest_alphabetic_value;
            return this;
        }
        
        public Builder summary(Summary summary) {
            response.summary = summary;
            return this;
        }
        
        public BfhlResponse build() {
            return response;
        }
    }
}