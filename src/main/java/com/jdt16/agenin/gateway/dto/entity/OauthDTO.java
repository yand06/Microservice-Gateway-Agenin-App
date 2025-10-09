package com.jdt16.agenin.gateway.dto.entity;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OauthDTO {

    @JsonProperty("user_id")
    private UUID usersOauthIDF;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String usersOauthCredentials;

    @JsonProperty("roles")
    private List<String> usersOauthRoles;
}
