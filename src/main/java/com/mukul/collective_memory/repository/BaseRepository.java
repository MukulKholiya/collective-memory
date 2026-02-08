package com.mukul.collective_memory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
@NoRepositoryBean
public interface BaseRepository<T> extends JpaRepository<T, UUID> {
    List<T> findByDeletedAtIsNull();
    Optional<T> findByIdAndDeletedAtIsNull(UUID id);
}
