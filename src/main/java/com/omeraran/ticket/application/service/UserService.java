package com.omeraran.ticket.application.service;

import com.omeraran.ticket.application.dto.user.UserCreateRequest;
import com.omeraran.ticket.application.dto.user.UserResponse;
import com.omeraran.ticket.domain.model.User;
import com.omeraran.ticket.domain.repository.UserRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class UserService {

	private final UserRepository userRepository;

	public UserResponse create(UserCreateRequest request) {
		User user = User.builder()
				.name(request.getName())
				.build();
		return toResponse(userRepository.save(user));
	}

	public UserResponse getById(Long id) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
		return toResponse(user);
	}

	public List<UserResponse> getAll() {
		return userRepository.findAll().stream().map(this::toResponse).toList();
	}

	public void delete(Long id) {
		if (userRepository.findById(id).isEmpty()) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
		}
		userRepository.deleteById(id);
	}

	private UserResponse toResponse(User user) {
		return UserResponse.builder()
				.id(user.getId())
				.name(user.getName())
				.build();
	}
}
