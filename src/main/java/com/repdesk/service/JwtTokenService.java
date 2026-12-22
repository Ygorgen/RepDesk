package com.repdesk.service;

import com.repdesk.config.TenantContext;
import com.repdesk.data.dto.v1.AuthResponseDTO;
import com.repdesk.data.dto.v1.AuthUserDTO;
import com.repdesk.model.AppUser;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@ConditionalOnProperty(
        name = "app.admin-provisioning.enabled",
        havingValue = "false",
        matchIfMissing = true
)
public class JwtTokenService {

    private static final long ACCESS_TOKEN_MINUTES = 15;

    private final JwtEncoder jwtEncoder;

    public JwtTokenService(JwtEncoder jwtEncoder) {
        this.jwtEncoder = jwtEncoder;
    }

    public AuthResponseDTO createResponse(AppUser user) {
        Instant now = Instant.now();
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("repdesk")
                .subject(user.getUsername())
                .issuedAt(now)
                .expiresAt(now.plus(ACCESS_TOKEN_MINUTES, ChronoUnit.MINUTES))
                .claim("uid", user.getId().toString())
                .claim("tenant", TenantContext.getTenant())
                .claim("roles", List.of(user.getRole().name()))
                .build();

        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
        String token = jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
        return new AuthResponseDTO(token, AuthUserDTO.from(user));
    }
}
