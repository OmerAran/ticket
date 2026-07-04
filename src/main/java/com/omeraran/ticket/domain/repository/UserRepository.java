package com.omeraran.ticket.domain.repository;

import com.omeraran.ticket.domain.model.User;
import java.util.List;
import java.util.Optional;

public interface UserRepository {

	User save(User user);

	Optional<User> findById(Long id);

	List<User> findAll();

	void deleteById(Long id);
}
