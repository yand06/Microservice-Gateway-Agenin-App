package com.jdt16.agenin.gateway.services.module.login;

import com.jdt16.agenin.gateway.dto.entity.OauthDTO;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public interface MUserLoginInterface {

    Optional<OauthDTO> findByUserID(UUID userEntityDTOId);

}
