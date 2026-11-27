package ru.sorm_data_loader_app.checko.dto;

import lombok.Data;
import java.util.Map;

@Data
public class CheckoBatchResponse {
    private boolean success;
    private Map<String, CheckoResponse> data;
    private String errorMessage;
}
