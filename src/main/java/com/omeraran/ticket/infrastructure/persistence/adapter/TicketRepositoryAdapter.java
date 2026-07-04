package com.omeraran.ticket.infrastructure.persistence.adapter;

import com.omeraran.ticket.domain.model.Ticket;
import com.omeraran.ticket.domain.repository.TicketRepository;
import com.omeraran.ticket.infrastructure.persistence.jpa.TicketJpaRepository;
import com.omeraran.ticket.infrastructure.persistence.mapper.TicketMapper;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class TicketRepositoryAdapter implements TicketRepository {

	private final TicketJpaRepository jpaRepository;

	@Override
	public Ticket save(Ticket ticket) {
		return TicketMapper.toDomain(jpaRepository.save(TicketMapper.toEntity(ticket)));
	}

	@Override
	public Optional<Ticket> findById(Long id) {
		return jpaRepository.findById(id).map(TicketMapper::toDomain);
	}

	@Override
	public List<Ticket> findAll() {
		return jpaRepository.findAll().stream().map(TicketMapper::toDomain).toList();
	}

	@Override
	public List<Ticket> findByConcertId(Long concertId) {
		return jpaRepository.findByConcertId(concertId).stream().map(TicketMapper::toDomain).toList();
	}

	@Override
	public List<Ticket> findByUserId(Long userId) {
		return jpaRepository.findByUserId(userId).stream().map(TicketMapper::toDomain).toList();
	}

	@Override
	public void deleteById(Long id) {
		jpaRepository.deleteById(id);
	}
}
