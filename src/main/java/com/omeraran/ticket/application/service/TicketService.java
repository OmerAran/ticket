package com.omeraran.ticket.application.service;

import com.omeraran.ticket.application.dto.ticket.TicketCreateRequest;
import com.omeraran.ticket.application.dto.ticket.TicketResponse;
import com.omeraran.ticket.domain.model.Concert;
import com.omeraran.ticket.domain.model.Ticket;
import com.omeraran.ticket.domain.repository.ConcertRepository;
import com.omeraran.ticket.domain.repository.TicketRepository;
import com.omeraran.ticket.domain.repository.UserRepository;
import java.time.Instant;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class TicketService {

	private final TicketRepository ticketRepository;
	private final ConcertRepository concertRepository;
	private final UserRepository userRepository;

	@Transactional
	public TicketResponse purchase(TicketCreateRequest request) {
		userRepository.findById(request.getUserId())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

		Concert concert = concertRepository.findById(request.getConcertId())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Concert not found"));

		if (concert.getAvailableTickets() <= 0) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "No tickets available");
		}

		concert.setAvailableTickets(concert.getAvailableTickets() - 1);
		concertRepository.save(concert);

		Ticket ticket = Ticket.builder()
				.concertId(request.getConcertId())
				.userId(request.getUserId())
				.purchasedAt(Instant.now())
				.build();

		return toResponse(ticketRepository.save(ticket));
	}

	public TicketResponse getById(Long id) {
		Ticket ticket = ticketRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket not found"));
		return toResponse(ticket);
	}

	public List<TicketResponse> getAll() {
		return ticketRepository.findAll().stream().map(this::toResponse).toList();
	}

	public List<TicketResponse> getByConcertId(Long concertId) {
		return ticketRepository.findByConcertId(concertId).stream().map(this::toResponse).toList();
	}

	public List<TicketResponse> getByUserId(Long userId) {
		return ticketRepository.findByUserId(userId).stream().map(this::toResponse).toList();
	}

	private TicketResponse toResponse(Ticket ticket) {
		return TicketResponse.builder()
				.id(ticket.getId())
				.concertId(ticket.getConcertId())
				.userId(ticket.getUserId())
				.purchasedAt(ticket.getPurchasedAt())
				.build();
	}
}
