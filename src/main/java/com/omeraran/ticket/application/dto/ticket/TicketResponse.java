package com.omeraran.ticket.application.dto.ticket;

import java.time.Instant;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class TicketResponse {

	private Long id;
	private Long concertId;
	private Long userId;
	private Instant purchasedAt;
}
