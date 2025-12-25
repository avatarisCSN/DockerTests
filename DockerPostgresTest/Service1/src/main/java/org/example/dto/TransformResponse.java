package org.example.dto;

import lombok.Data;

@Data
public class TransformResponse {
    private String result;

    public TransformResponse(String result) { this.result = result; }
    public String getResult() { return result; }
}