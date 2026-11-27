package ru.sorm_data_loader_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.sorm_data_loader_app.entity.OfferingEntity;

import java.util.Collection;
import java.util.UUID;

public interface OfferingRepository extends JpaRepository<OfferingEntity, UUID> {
    OfferingEntity getCompanyOfferingEntityById(UUID id);

    Collection<OfferingEntity> getCompanyOfferingEntitiesByCompanyCartEntity_CompanyId(long id);

    @Query(nativeQuery = true, value = """
            select * from offering
            where state = 'NEW'
            order by last_sent_date nulls first,
                     created_date
            limit 1;
            """)
    OfferingEntity getOldestActualCompany();
}
