package com.tejas.bfhl_api.dto;

public class Summary {
    private int total_elements_received;
    private int valid_elements_processed;
    private int invalid_elements_ignored;
    
    public Summary() {
    }
    
    public Summary(int total_elements_received, int valid_elements_processed, int invalid_elements_ignored) {
        this.total_elements_received = total_elements_received;
        this.valid_elements_processed = valid_elements_processed;
        this.invalid_elements_ignored = invalid_elements_ignored;
    }
    
    public int getTotal_elements_received() {
        return total_elements_received;
    }
    
    public void setTotal_elements_received(int total_elements_received) {
        this.total_elements_received = total_elements_received;
    }
    
    public int getValid_elements_processed() {
        return valid_elements_processed;
    }
    
    public void setValid_elements_processed(int valid_elements_processed) {
        this.valid_elements_processed = valid_elements_processed;
    }
    
    public int getInvalid_elements_ignored() {
        return invalid_elements_ignored;
    }
    
    public void setInvalid_elements_ignored(int invalid_elements_ignored) {
        this.invalid_elements_ignored = invalid_elements_ignored;
    }
}