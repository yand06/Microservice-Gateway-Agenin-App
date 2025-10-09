package com.jdt16.agenin.gateway.services.module.login;

import com.jdt16.agenin.gateway.dto.entity.OauthDTO;
import com.jdt16.agenin.gateway.dto.entity.UserEntityDTO;
import com.jdt16.agenin.gateway.model.repositories.MUsersRepositories;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MUserLoginImplementation {
    private final MUsersRepositories mUsersRepositories;

    public Optional<OauthDTO> findByUserID(UUID userEntityDTOId) {
        OauthDTO oauthDTO = new OauthDTO();
        Optional<UserEntityDTO> userEntityDTO = mUsersRepositories.findByUserEntityDTOId(userEntityDTOId);

        if(userEntityDTO.isPresent()) {

            UserEntityDTO entityDTO = userEntityDTO.get();

            oauthDTO.setUsersOauthIDF(entityDTO.getUserEntityDTOId());
            oauthDTO.setUsersOauthCredentials(entityDTO.getUserEntityDTOPassword());
            oauthDTO.setUsersOauthRoles(
                    List.of("ADMIN")
            );
        }

        return Optional.of(oauthDTO);
    }
}
