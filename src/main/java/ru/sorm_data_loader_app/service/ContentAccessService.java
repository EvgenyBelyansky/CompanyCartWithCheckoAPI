package ru.sorm_data_loader_app.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.sorm_data_loader_app.mapper.ContentAccessMapper;
import ru.sorm_data_loader_app.repository.ContentAccessRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class ContentAccessService {

    private final ContentAccessRepository repository;
    private final ContentAccessMapper mapper;





}
