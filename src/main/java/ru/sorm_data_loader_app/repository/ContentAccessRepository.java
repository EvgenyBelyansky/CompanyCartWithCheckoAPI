package ru.sorm_data_loader_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.sorm_data_loader_app.entity.ContentAccessEntity;

import java.util.UUID;

public interface ContentAccessRepository extends JpaRepository<ContentAccessEntity, UUID> {
}
