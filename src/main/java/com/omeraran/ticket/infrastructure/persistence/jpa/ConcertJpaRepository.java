package com.omeraran.ticket.infrastructure.persistence.jpa;

import com.omeraran.ticket.infrastructure.persistence.entity.ConcertEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConcertJpaRepository extends JpaRepository<ConcertEntity, Long> {
}
