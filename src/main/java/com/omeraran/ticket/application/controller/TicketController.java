package com.omeraran.ticket.application.controller;

import com.omeraran.ticket.application.dto.ticket.TicketCreateRequest;
import com.omeraran.ticket.application.dto.ticket.TicketResponse;
import com.omeraran.ticket.application.service.TicketService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

	private final TicketService ticketService;

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public TicketResponse purchase(@Valid @RequestBody TicketCreateRequest request) {
		return ticketService.purchase(request);
	}

	@GetMapping("/{id}")
	public TicketResponse getById(@PathVariable Long id) {
		return ticketService.getById(id);
	}

	@GetMapping
	public List<TicketResponse> getAll() {
		return ticketService.getAll();
	}

	@GetMapping("/concert/{concertId}")
	public List<TicketResponse> getByConcertId(@PathVariable Long concertId) {
		return ticketService.getByConcertId(concertId);
	}

	@GetMapping("/user/{userId}")
	public List<TicketResponse> getByUserId(@PathVariable Long userId) {
		return ticketService.getByUserId(userId);
	}
}
