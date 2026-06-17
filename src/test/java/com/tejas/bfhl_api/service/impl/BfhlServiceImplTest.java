package com.tejas.bfhl_api.service.impl;

import com.tejas.bfhl_api.dto.BfhlRequest;
import com.tejas.bfhl_api.dto.BfhlResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class BfhlServiceImplTest {
    
    private BfhlServiceImpl bfhlService;
    
    @BeforeEach
    void setUp() {
        bfhlService = new BfhlServiceImpl();
    }
    
    @Test
    void shouldProcessValidData() {
        // Given
        List<String> data = Arrays.asList("A", "1", "22", "$", "B", "7");
        BfhlRequest request = new BfhlRequest(data);
        String requestId = "test-request-id";
        
        // When
        BfhlResponse response = bfhlService.processData(request, requestId);
        
        // Then
        assertNotNull(response);
        assertTrue(response.isIs_success());
        assertEquals(requestId, response.getRequest_id());
        assertEquals(2, response.getOdd_numbers().size()); // 1 and 7 are odd
        assertEquals(1, response.getEven_numbers().size()); // 22 is even
        assertEquals(2, response.getAlphabets().size());
        assertEquals(1, response.getSpecial_characters().size());
        assertEquals(30.0, response.getSum());
        assertEquals(22.0, response.getLargest_number());
        assertEquals(1.0, response.getSmallest_number());
        assertEquals(2, response.getAlphabet_count());
        assertEquals(3, response.getNumber_count());
        assertEquals(1, response.getSpecial_character_count());
        assertFalse(response.isContains_duplicates());
        assertEquals(6, response.getUnique_element_count());
        assertNotNull(response.getAlphabet_frequency());
    }
    
    @Test
    void shouldHandleDuplicateValues() {
        // Given
        List<String> data = Arrays.asList("A", "A", "1", "1", "$");
        BfhlRequest request = new BfhlRequest(data);
        String requestId = "test-request-id";
        
        // When
        BfhlResponse response = bfhlService.processData(request, requestId);
        
        // Then
        assertNotNull(response);
        assertTrue(response.isContains_duplicates());
        assertEquals(3, response.getUnique_element_count());
    }
    
    @Test
    void shouldIgnoreInvalidInputs() {
        // Given
        List<String> data = Arrays.asList("A", "", "   ", "null", "1");
        BfhlRequest request = new BfhlRequest(data);
        String requestId = "test-request-id";
        
        // When
        BfhlResponse response = bfhlService.processData(request, requestId);
        
        // Then
        assertNotNull(response);
        assertEquals(5, response.getSummary().getTotal_elements_received());
        assertEquals(3, response.getSummary().getInvalid_elements_ignored());
        assertEquals(2, response.getUnique_element_count());
    }
    
    @Test
    void shouldHandleAlphanumericValues() {
        // Given
        List<String> data = Arrays.asList("A1B2", "Test123", "ABC123");
        BfhlRequest request = new BfhlRequest(data);
        String requestId = "test-request-id";
        
        // When
        BfhlResponse response = bfhlService.processData(request, requestId);
        
        // Then
        assertNotNull(response);
        assertTrue(response.getNumber_count() > 0);
        assertTrue(response.getAlphabet_count() > 0);
    }
    
    @Test
    void shouldGenerateRequestIdIfNotProvided() {
        // Given
        List<String> data = Arrays.asList("A", "1");
        BfhlRequest request = new BfhlRequest(data);
        
        // When
        BfhlResponse response = bfhlService.processData(request, null);
        
        // Then
        assertNotNull(response);
        assertNotNull(response.getRequest_id());
        assertFalse(response.getRequest_id().isEmpty());
    }
    
    @Test
    void shouldProcessNegativeNumbers() {
        // Given
        List<String> data = Arrays.asList("-10", "-25.5", "5");
        BfhlRequest request = new BfhlRequest(data);
        String requestId = "test-request-id";
        
        // When
        BfhlResponse response = bfhlService.processData(request, requestId);
        
        // Then
        assertNotNull(response);
        assertEquals(3, response.getNumber_count());
        assertEquals(2, response.getOdd_numbers().size());
        assertEquals(1, response.getEven_numbers().size());
        assertEquals(-30.5, response.getSum());
        assertEquals(5.0, response.getLargest_number());
        assertEquals(-25.5, response.getSmallest_number());
    }
    
    @Test
    void shouldCalculateAlphabetFrequency() {
        // Given
        List<String> data = Arrays.asList("A", "B", "A", "C", "B", "A");
        BfhlRequest request = new BfhlRequest(data);
        String requestId = "test-request-id";
        
        // When
        BfhlResponse response = bfhlService.processData(request, requestId);
        
        // Then
        assertNotNull(response);
        assertNotNull(response.getAlphabet_frequency());
        assertEquals(3, response.getAlphabet_frequency().get('A'));
        assertEquals(2, response.getAlphabet_frequency().get('B'));
        assertEquals(1, response.getAlphabet_frequency().get('C'));
    }
    
    @Test
    void shouldCalculateVowelCount() {
        // Given
        List<String> data = Arrays.asList("A", "E", "I", "O", "U", "B", "C", "D");
        BfhlRequest request = new BfhlRequest(data);
        String requestId = "test-request-id";
        
        // When
        BfhlResponse response = bfhlService.processData(request, requestId);
        
        // Then
        assertNotNull(response);
        assertEquals(5, response.getVowel_count());
    }
    
    @Test
    void shouldFindLongestAndShortestAlphabeticValues() {
        // Given
        List<String> data = Arrays.asList("A", "BC", "DEF", "GHIJ", "K");
        BfhlRequest request = new BfhlRequest(data);
        String requestId = "test-request-id";
        
        // When
        BfhlResponse response = bfhlService.processData(request, requestId);
        
        // Then
        assertNotNull(response);
        assertEquals("GHIJ", response.getLongest_alphabetic_value());
        assertEquals("A", response.getShortest_alphabetic_value());
    }
}