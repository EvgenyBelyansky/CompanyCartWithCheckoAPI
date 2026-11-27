package ru.sorm_data_loader_app.dto.content_access;

import lombok.Builder;
import lombok.Getter;

@Builder
public class ContentAccessCsvDto {

    @Getter
    private Long companyId;

    private String url;

    @Builder.Default
    private String description = "";

    @Getter
    private Long accessTimestamp;

    private String clientIp;

    private Integer clientPort;

    @Builder.Default
    @Getter
    private Integer clientProtocol = null;

    private String serverIp;

    private Integer serverPort;

    @Builder.Default
    @Getter
    private Integer serverProtocol = null;

    public String getUrl() {
        return formatWithSingleQuotes(url);
    }

    public String getDescription() {
        return formatWithSingleQuotes(description);
    }

    public String getClientIp() {
        return formatWithSingleQuotes(clientIp);
    }


    public String getServerIp() {
        return formatWithSingleQuotes(serverIp);
    }


    private String formatWithSingleQuotes(String value) {
        if (value == null || value.trim().isEmpty()) {
            return "";
        }
        String escaped = value.replace("\"", "\\\"");
        return "\"" + escaped + "\"";
    }

}
