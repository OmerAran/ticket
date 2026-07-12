package com.omeraran.ticket.application.dto.ticket;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TicketCreateRequest {

	@NotNull
	private Long concertId;

	@NotNull
	private Long userId;
}
