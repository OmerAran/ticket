package com.omeraran.ticket.application.dto.concert;

import java.math.BigDecimal;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ConcertResponse {

	private Long id;
	private String name;
	private int capacity;
	private BigDecimal price;
	private int availableTickets;
}
