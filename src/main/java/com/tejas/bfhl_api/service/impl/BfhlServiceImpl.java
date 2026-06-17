package com.tejas.bfhl_api.service.impl;

import com.tejas.bfhl_api.dto.BfhlRequest;
import com.tejas.bfhl_api.dto.BfhlResponse;
import com.tejas.bfhl_api.dto.Summary;
import com.tejas.bfhl_api.service.BfhlService;
import com.tejas.bfhl_api.util.DataProcessor;
import com.tejas.bfhl_api.util.ValidationUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class BfhlServiceImpl implements BfhlService {

    private static final Logger logger = LoggerFactory.getLogger(BfhlServiceImpl.class);

    @Override
    public BfhlResponse processData(BfhlRequest request, String requestId) {
        long startTime = System.currentTimeMillis();

        // Generate request ID if not provided
        String finalRequestId = (requestId != null && !requestId.trim().isEmpty())
                ? requestId
                : UUID.randomUUID().toString();
        logger.info("Processing BFHL request with ID: {}", finalRequestId);

        List<String> rawData = request.getData() != null ? request.getData() : Collections.emptyList();
        int totalElementsReceived = rawData.size();

        // Remove null, empty, whitespace-only and literal "null" strings
        List<String> cleanData = rawData.stream()
                .filter(ValidationUtils::isValidString)
                .collect(Collectors.toList());

        int invalidElementsIgnored = totalElementsReceived - cleanData.size();
        logger.debug("Ignored {} invalid elements", invalidElementsIgnored);

        // Determine uniqueness (used for reporting only; processing keeps all valid elements)
        Set<String> uniqueSet = new LinkedHashSet<>(cleanData);
        boolean containsDuplicates = cleanData.size() != uniqueSet.size();
        int uniqueElementCount = uniqueSet.size();

        logger.debug("{} valid elements, {} unique ({} duplicates)",
                cleanData.size(), uniqueElementCount, cleanData.size() - uniqueElementCount);

        // Process all valid data (categorisation and frequency consider every occurrence)
        DataProcessor.ProcessedResult result = DataProcessor.processData(cleanData);

        // Build response
        BfhlResponse response = new BfhlResponse.Builder()
                .is_success(true)
                .request_id(finalRequestId)
                .odd_numbers(result.getOddNumbers())
                .even_numbers(result.getEvenNumbers())
                .alphabets(result.getAlphabets())
                .special_characters(result.getSpecialCharacters())
                .sum(result.getSum())
                .largest_number(result.getLargestNumber())
                .smallest_number(result.getSmallestNumber())
                .alphabet_count(result.getAlphabetCount())
                .number_count(result.getNumberCount())
                .special_character_count(result.getSpecialCharacterCount())
                .contains_duplicates(containsDuplicates)
                .processing_time_ms(System.currentTimeMillis() - startTime)
                .alphabet_frequency(result.getAlphabetFrequency())
                .unique_element_count(uniqueElementCount)
                .sorted_numbers(result.getSortedNumbers())
                .vowel_count(result.getVowelCount())
                .longest_alphabetic_value(result.getLongestAlphabeticValue())
                .shortest_alphabetic_value(result.getShortestAlphabeticValue())
                .summary(new Summary(totalElementsReceived, cleanData.size(), invalidElementsIgnored))
                .build();

        logger.info("BFHL request processed successfully. Processing time: {} ms",
                response.getProcessing_time_ms());

        return response;
    }
}
