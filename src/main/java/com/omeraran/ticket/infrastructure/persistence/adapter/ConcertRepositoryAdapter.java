package com.omeraran.ticket.infrastructure.persistence.adapter;

import com.omeraran.ticket.domain.model.Concert;
import com.omeraran.ticket.domain.repository.ConcertRepository;
import com.omeraran.ticket.infrastructure.persistence.jpa.ConcertJpaRepository;
import com.omeraran.ticket.infrastructure.persistence.mapper.ConcertMapper;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class ConcertRepositoryAdapter implements ConcertRepository {

	private final ConcertJpaRepository jpaRepository;

	@Override
	public Concert save(Concert concert) {
		return ConcertMapper.toDomain(jpaRepository.save(ConcertMapper.toEntity(concert)));
	}

	@Override
	public Optional<Concert> findById(Long id) {
		return jpaRepository.findById(id).map(ConcertMapper::toDomain);
	}

	@Override
	public List<Concert> findAll() {
		return jpaRepository.findAll().stream().map(ConcertMapper::toDomain).toList();
	}

	@Override
	public void deleteById(Long id) {
		jpaRepository.deleteById(id);
	}
}
