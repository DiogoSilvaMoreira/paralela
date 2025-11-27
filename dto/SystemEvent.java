package com.example.bookservice.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SystemEvent implements Serializable {
    private String service;
    private String eventType;
    private String timestamp;
    private String details;
    private Object payload;
}