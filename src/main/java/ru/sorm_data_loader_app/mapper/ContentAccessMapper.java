package ru.sorm_data_loader_app.mapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.sorm_data_loader_app.dto.content_access.ContentAccessCsvDto;
import ru.sorm_data_loader_app.entity.ContentAccessEntity;
import ru.sorm_data_loader_app.repository.ContentAccessRepository;

import java.time.LocalDate;
import java.time.ZoneOffset;

@Component
@RequiredArgsConstructor
public class ContentAccessMapper {

    private final ContentAccessRepository contentAccessRepository;

    public ContentAccessCsvDto fromEntityToCsvDto(ContentAccessEntity entity) {
        return ContentAccessCsvDto.builder()
                .companyId(entity.getCompanyCartEntity().getCompanyId())
                .url(entity.getUrl())
                .description(entity.getDescription())
                .accessTimestamp(fromLocalDateToLong(entity.getAccessDate()))
                .clientIp(entity.getClientIp())
                .clientPort(entity.getClientPort())
                .clientProtocol(entity.getClientProtocol())
                .serverIp(entity.getServerIp())
                .serverPort(entity.getServerPort())
                .serverProtocol(entity.getServerProtocol())
                .build();
    }

    private Long fromLocalDateToLong(LocalDate date) {
        if (date == null) {
            return null;
        }
        return date.atStartOfDay().toEpochSecond(ZoneOffset.UTC);
    }
}
