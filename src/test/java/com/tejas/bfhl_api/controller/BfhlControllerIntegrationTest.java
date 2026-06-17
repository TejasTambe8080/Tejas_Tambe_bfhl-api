package com.tejas.bfhl_api.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tejas.bfhl_api.dto.BfhlRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class BfhlControllerIntegrationTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    @Test
    void shouldProcessBfhlRequestSuccessfully() throws Exception {
        // Given
        List<String> data = Arrays.asList("A", "1", "22", "$", "B", "7");
        BfhlRequest request = new BfhlRequest(data);
        String requestId = "test-integration-id";
        
        // When & Then
        mockMvc.perform(post("/api/v1/bfhl")
                .header("X-Request-Id", requestId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_success").value(true))
                .andExpect(jsonPath("$.request_id").value(requestId))
                .andExpect(jsonPath("$.odd_numbers").isArray())
                .andExpect(jsonPath("$.even_numbers").isArray())
                .andExpect(jsonPath("$.alphabets").isArray())
                .andExpect(jsonPath("$.special_characters").isArray())
                .andExpect(jsonPath("$.sum").value(30.0))
                .andExpect(jsonPath("$.largest_number").value(22.0))
                .andExpect(jsonPath("$.smallest_number").value(1.0))
                .andExpect(jsonPath("$.alphabet_count").value(2))
                .andExpect(jsonPath("$.number_count").value(3))
                .andExpect(jsonPath("$.special_character_count").value(1))
                .andExpect(jsonPath("$.contains_duplicates").value(false))
                .andExpect(jsonPath("$.unique_element_count").value(6))
                .andExpect(jsonPath("$.summary.total_elements_received").value(6))
                .andExpect(jsonPath("$.summary.valid_elements_processed").value(6))
                .andExpect(jsonPath("$.summary.invalid_elements_ignored").value(0));
    }
    
    @Test
    void shouldHandleEmptyData() throws Exception {
        // Given
        List<String> data = Arrays.asList();
        BfhlRequest request = new BfhlRequest(data);
        
        // When & Then
        mockMvc.perform(post("/api/v1/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_success").value(true))
                .andExpect(jsonPath("$.number_count").value(0))
                .andExpect(jsonPath("$.alphabet_count").value(0))
                .andExpect(jsonPath("$.summary.total_elements_received").value(0))
                .andExpect(jsonPath("$.summary.valid_elements_processed").value(0))
                .andExpect(jsonPath("$.summary.invalid_elements_ignored").value(0));
    }
    
    @Test
    void shouldHandleNullData() throws Exception {
        // Given - null data is not allowed by validation
        String invalidRequest = "{\"data\": null}";
        
        // When & Then
        mockMvc.perform(post("/api/v1/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content(invalidRequest))
                .andExpect(status().isBadRequest());
    }
    
    @Test
    void shouldHandleInvalidRequestFormat() throws Exception {
        // Given
        String invalidRequest = "{\"invalid\": \"data\"}";
        
        // When & Then
        mockMvc.perform(post("/api/v1/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content(invalidRequest))
                .andExpect(status().isBadRequest());
    }
    
    @Test
    void shouldReturnHealthStatus() throws Exception {
        mockMvc.perform(get("/api/v1/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }
    
    @Test
    void shouldHandleAlphanumericData() throws Exception {
        // Given
        List<String> data = Arrays.asList("A1B2", "Test123", "ABC123", "-10", "25.5");
        BfhlRequest request = new BfhlRequest(data);
        
        // When & Then
        mockMvc.perform(post("/api/v1/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_success").value(true))
                .andExpect(jsonPath("$.number_count").exists())
                .andExpect(jsonPath("$.alphabet_count").exists())
                .andExpect(jsonPath("$.alphabet_frequency").isMap())
                .andExpect(jsonPath("$.processing_time_ms").exists());
    }
    
    @Test
    void shouldGenerateRequestIdWhenNotProvided() throws Exception {
        // Given
        List<String> data = Arrays.asList("A", "1", "2");
        BfhlRequest request = new BfhlRequest(data);
        
        // When & Then
        MvcResult result = mockMvc.perform(post("/api/v1/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.request_id").exists())
                .andReturn();
        
        String responseBody = result.getResponse().getContentAsString();
        assertTrue(responseBody.contains("request_id"));
    }
}