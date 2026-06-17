package com.tejas.bfhl_api.controller;

import com.tejas.bfhl_api.dto.BfhlRequest;
import com.tejas.bfhl_api.dto.BfhlResponse;
import com.tejas.bfhl_api.service.BfhlService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class BfhlController {
    
    private static final Logger logger = LoggerFactory.getLogger(BfhlController.class);
    
    @Autowired
    private BfhlService bfhlService;
    
    @PostMapping("/bfhl")
    public ResponseEntity<BfhlResponse> processData(
            @RequestHeader(value = "X-Request-Id", required = false) String requestId,
            @Valid @RequestBody BfhlRequest request) {
        
        logger.info("Received BFHL request with Request-ID: {}", requestId);
        logger.debug("Request data: {}", request.getData());
        
        BfhlResponse response = bfhlService.processData(request, requestId);
        
        logger.info("BFHL request processed successfully. Request-ID: {}", requestId);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        logger.debug("Health check endpoint called");
        return ResponseEntity.ok(Collections.singletonMap("status", "UP"));
    }
}