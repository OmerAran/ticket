package com.omeraran.ticket.infrastructure.persistence.mapper;

import com.omeraran.ticket.domain.model.Concert;
import com.omeraran.ticket.infrastructure.persistence.entity.ConcertEntity;

public final class ConcertMapper {

	private ConcertMapper() {
	}

	public static ConcertEntity toEntity(Concert concert) {
		return ConcertEntity.builder()
				.id(concert.getId())
				.name(concert.getName())
				.capacity(concert.getCapacity())
				.price(concert.getPrice())
				.availableTickets(concert.getAvailableTickets())
				.build();
	}

	public static Concert toDomain(ConcertEntity entity) {
		return Concert.builder()
				.id(entity.getId())
				.name(entity.getName())
				.capacity(entity.getCapacity())
				.price(entity.getPrice())
				.availableTickets(entity.getAvailableTickets())
				.build();
	}
}
