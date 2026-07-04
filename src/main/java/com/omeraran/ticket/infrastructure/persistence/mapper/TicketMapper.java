package com.omeraran.ticket.infrastructure.persistence.mapper;

import com.omeraran.ticket.domain.model.Ticket;
import com.omeraran.ticket.infrastructure.persistence.entity.TicketEntity;

public final class TicketMapper {

	private TicketMapper() {
	}

	public static TicketEntity toEntity(Ticket ticket) {
		return TicketEntity.builder()
				.id(ticket.getId())
				.concertId(ticket.getConcertId())
				.userId(ticket.getUserId())
				.purchasedAt(ticket.getPurchasedAt())
				.build();
	}

	public static Ticket toDomain(TicketEntity entity) {
		return Ticket.builder()
				.id(entity.getId())
				.concertId(entity.getConcertId())
				.userId(entity.getUserId())
				.purchasedAt(entity.getPurchasedAt())
				.build();
	}
}
