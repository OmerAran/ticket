package com.omeraran.ticket.application.controller;

import com.omeraran.ticket.application.dto.concert.ConcertCreateRequest;
import com.omeraran.ticket.application.dto.concert.ConcertResponse;
import com.omeraran.ticket.application.service.ConcertService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/concerts")
@RequiredArgsConstructor
public class ConcertController {

	private final ConcertService concertService;

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ConcertResponse create(@Valid @RequestBody ConcertCreateRequest request) {
		return concertService.create(request);
	}

	@GetMapping("/{id}")
	public ConcertResponse getById(@PathVariable Long id) {
		return concertService.getById(id);
	}

	@GetMapping
	public List<ConcertResponse> getAll() {
		return concertService.getAll();
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long id) {
		concertService.delete(id);
	}
}
