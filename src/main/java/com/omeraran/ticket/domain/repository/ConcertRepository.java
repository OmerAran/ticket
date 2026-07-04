package com.omeraran.ticket.domain.repository;

import com.omeraran.ticket.domain.model.Concert;
import java.util.List;
import java.util.Optional;

public interface ConcertRepository {

	Concert save(Concert concert);

	Optional<Concert> findById(Long id);

	List<Concert> findAll();

	void deleteById(Long id);
}
