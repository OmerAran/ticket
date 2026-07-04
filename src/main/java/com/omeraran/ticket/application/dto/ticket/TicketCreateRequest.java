package com.omeraran.ticket.application.dto.ticket;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TicketCreateRequest {

	private Long concertId;
	private Long userId;
}
