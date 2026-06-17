package com.tejas.bfhl_api.service;

import com.tejas.bfhl_api.dto.BfhlRequest;
import com.tejas.bfhl_api.dto.BfhlResponse;

public interface BfhlService {
    BfhlResponse processData(BfhlRequest request, String requestId);
}