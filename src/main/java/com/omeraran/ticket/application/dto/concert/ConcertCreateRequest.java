package com.omeraran.ticket.application.dto.concert;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ConcertCreateRequest {

	private String name;
	private int capacity;
	private BigDecimal price;
	private Integer availableTickets;
}
