package com.omeraran.ticket.infrastructure.persistence.mapper;

import com.omeraran.ticket.domain.model.User;
import com.omeraran.ticket.infrastructure.persistence.entity.UserEntity;

public final class UserMapper {

	private UserMapper() {
	}

	public static UserEntity toEntity(User user) {
		return UserEntity.builder()
				.id(user.getId())
				.name(user.getName())
				.build();
	}

	public static User toDomain(UserEntity entity) {
		return User.builder()
				.id(entity.getId())
				.name(entity.getName())
				.build();
	}
}
