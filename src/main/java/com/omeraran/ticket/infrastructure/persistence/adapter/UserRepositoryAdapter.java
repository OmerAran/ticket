package com.omeraran.ticket.infrastructure.persistence.adapter;

import com.omeraran.ticket.domain.model.User;
import com.omeraran.ticket.domain.repository.UserRepository;
import com.omeraran.ticket.infrastructure.persistence.jpa.UserJpaRepository;
import com.omeraran.ticket.infrastructure.persistence.mapper.UserMapper;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class UserRepositoryAdapter implements UserRepository {

	private final UserJpaRepository jpaRepository;

	@Override
	public User save(User user) {
		return UserMapper.toDomain(jpaRepository.save(UserMapper.toEntity(user)));
	}

	@Override
	public Optional<User> findById(Long id) {
		return jpaRepository.findById(id).map(UserMapper::toDomain);
	}

	@Override
	public List<User> findAll() {
		return jpaRepository.findAll().stream().map(UserMapper::toDomain).toList();
	}

	@Override
	public void deleteById(Long id) {
		jpaRepository.deleteById(id);
	}
}
