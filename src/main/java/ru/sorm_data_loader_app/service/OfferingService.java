package ru.sorm_data_loader_app.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.supercsv.io.CsvBeanWriter;
import org.supercsv.io.ICsvBeanWriter;
import org.supercsv.prefs.CsvPreference;
import ru.sorm_data_loader_app.dto.offering.OfferingCsvDto;
import ru.sorm_data_loader_app.dto.offering.OfferingInputDto;
import ru.sorm_data_loader_app.dto.offering.OfferingOutputDto;
import ru.sorm_data_loader_app.entity.OfferingEntity;
import ru.sorm_data_loader_app.mapper.OfferingMapper;
import ru.sorm_data_loader_app.repository.OfferingRepository;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class OfferingService {

    private final OfferingRepository offeringRepository;
    private final OfferingMapper offeringMapper;
    private final Clock clock;

    @Transactional
    public OfferingOutputDto addOffering(OfferingInputDto inputDto) {
        return offeringMapper.fromEntityToOutputDto(
                offeringRepository.save(offeringMapper.fromInputDtoToEntity(inputDto.getCompanyId(), inputDto))
        );
    }


    @Transactional(readOnly = true)
    public OfferingOutputDto getOfferingById(UUID id) {
        return offeringMapper.fromEntityToOutputDto(offeringRepository.getCompanyOfferingEntityById(id));
    }

    @Transactional(readOnly = true)
    public Collection<OfferingOutputDto> findOfferingByCompanyId(long id) {

        List<OfferingEntity> offeringEntityList = offeringRepository
                .getCompanyOfferingEntitiesByCompanyCartEntity_CompanyId(id).stream()
                .toList();
        return offeringEntityList.stream()
                .map(offeringMapper::fromEntityToOutputDto)
                .toList();
    }


    public byte[] getOldestActualOfferingAsByteArray() {
        OfferingEntity entity = offeringRepository.getOldestActualCompany();
        OfferingCsvDto offeringCsvDto = offeringMapper.fromEntityToCsvDto(entity);
        try (ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
             ICsvBeanWriter writer = new CsvBeanWriter(
                     new OutputStreamWriter(byteArrayOutputStream),
                     CsvPreference.STANDARD_PREFERENCE
             )) {

            final String[] nameMapping = {
                    "companyId",
                    "name",
                    "registerDate",
                    "updateDate",
                    "unregisterDate",
                    "additionalInfo"
            };

            writer.write(offeringCsvDto, nameMapping);
            writer.flush();

            String result = byteArrayOutputStream.toString(StandardCharsets.UTF_8);

            result = result.replaceAll("\"\"\"", "\"");
            result = result.replaceAll("\"\"", "\"");
            result = result.replace("\\\"", "\"");

            entity.markAsInProgress(clock.instant());
            return result.getBytes(StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
