package com.jdt16.agenin.gateway.model.repositories;

import com.jdt16.agenin.gateway.dto.entity.UserEntityDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface MUsersRepositories extends JpaRepository<UserEntityDTO, UUID> {

    Optional<UserEntityDTO> findByUserEntityDTOId(UUID userId);
}
