package ru.sorm_data_loader_app.elastic_search;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ElasticSearchService {

    private final ElasticSearchFeignClient elasticSearchFeignClient;
}
