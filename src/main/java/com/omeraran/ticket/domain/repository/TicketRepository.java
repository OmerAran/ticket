package com.omeraran.ticket.domain.repository;

import com.omeraran.ticket.domain.model.Ticket;
import java.util.List;
import java.util.Optional;

public interface TicketRepository {

	Ticket save(Ticket ticket);

	Optional<Ticket> findById(Long id);

	List<Ticket> findAll();

	List<Ticket> findByConcertId(Long concertId);

	List<Ticket> findByUserId(Long userId);

	void deleteById(Long id);
}
