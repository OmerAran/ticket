package com.omeraran.ticket.infrastructure.persistence.jpa;

import com.omeraran.ticket.infrastructure.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserJpaRepository extends JpaRepository<UserEntity, Long> {
}
