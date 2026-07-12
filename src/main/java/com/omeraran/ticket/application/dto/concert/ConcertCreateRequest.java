package com.omeraran.ticket.application.dto.concert;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ConcertCreateRequest {

	@NotBlank
	private String name;

	@Positive
	private int capacity;

	@NotNull
	@Positive
	private BigDecimal price;

	@PositiveOrZero
	private Integer availableTickets;
}
