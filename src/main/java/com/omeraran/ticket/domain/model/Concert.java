package com.omeraran.ticket.domain.model;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Concert {

	private Long id;
	private String name;
	private int capacity;
	private BigDecimal price;
	private int availableTickets;
}
