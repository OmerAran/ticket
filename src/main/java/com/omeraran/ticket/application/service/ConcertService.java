package com.omeraran.ticket.application.service;

import com.omeraran.ticket.application.dto.concert.ConcertCreateRequest;
import com.omeraran.ticket.application.dto.concert.ConcertResponse;
import com.omeraran.ticket.domain.model.Concert;
import com.omeraran.ticket.domain.repository.ConcertRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class ConcertService {

	private final ConcertRepository concertRepository;

	public ConcertResponse create(ConcertCreateRequest request) {
		int availableTickets = request.getAvailableTickets() != null
				? request.getAvailableTickets()
				: request.getCapacity();

		Concert concert = Concert.builder()
				.name(request.getName())
				.capacity(request.getCapacity())
				.price(request.getPrice())
				.availableTickets(availableTickets)
				.build();

		return toResponse(concertRepository.save(concert));
	}

	public ConcertResponse getById(Long id) {
		Concert concert = concertRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Concert not found"));
		return toResponse(concert);
	}

	public List<ConcertResponse> getAll() {
		return concertRepository.findAll().stream().map(this::toResponse).toList();
	}

	public void delete(Long id) {
		if (concertRepository.findById(id).isEmpty()) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Concert not found");
		}
		concertRepository.deleteById(id);
	}

	private ConcertResponse toResponse(Concert concert) {
		return ConcertResponse.builder()
				.id(concert.getId())
				.name(concert.getName())
				.capacity(concert.getCapacity())
				.price(concert.getPrice())
				.availableTickets(concert.getAvailableTickets())
				.build();
	}
}
