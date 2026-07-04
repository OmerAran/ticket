package com.omeraran.ticket.infrastructure.persistence.jpa;

import com.omeraran.ticket.infrastructure.persistence.entity.TicketEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketJpaRepository extends JpaRepository<TicketEntity, Long> {

	List<TicketEntity> findByConcertId(Long concertId);

	List<TicketEntity> findByUserId(Long userId);
}
