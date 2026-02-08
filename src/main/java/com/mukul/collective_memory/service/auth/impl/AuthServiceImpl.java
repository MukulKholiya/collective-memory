package com.mukul.collective_memory.service.auth.impl;
import com.mukul.collective_memory.dto.auth.LoginRequest;
import com.mukul.collective_memory.dto.auth.RegisterOrgRequest;
import com.mukul.collective_memory.entity.Organisation;
import com.mukul.collective_memory.entity.OrganisationUser;
import com.mukul.collective_memory.entity.User;
import com.mukul.collective_memory.enums.OrgPlan;
import com.mukul.collective_memory.enums.OrgRole;
import com.mukul.collective_memory.exception.auth.AccessDeniedException;
import com.mukul.collective_memory.exception.auth.InvalidCredentialException;
import com.mukul.collective_memory.repository.OrganisationRepository;
import com.mukul.collective_memory.repository.OrganisationUserRepository;
import com.mukul.collective_memory.repository.UserRepository;
import com.mukul.collective_memory.security.jwt.JwtUtil;
import com.mukul.collective_memory.service.auth.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final OrganisationRepository organisationRepository;
    private final OrganisationUserRepository organisationUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthServiceImpl(
            UserRepository userRepository,
            OrganisationRepository organisationRepository,
            OrganisationUserRepository organisationUserRepository,
            PasswordEncoder passwordEncoder,
            JwtUtil jwtUtil
    ) {
        this.userRepository = userRepository;
        this.organisationRepository = organisationRepository;
        this.organisationUserRepository = organisationUserRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    /**
     * CORE AUTH LOGIC (single source of truth)
     */
    @Override
    public String authenticate(String email, String password, UUID orgId) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new InvalidCredentialException("Invalid credentials"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new InvalidCredentialException("Invalid credentials");
        }

        OrganisationUser orgUser =
                organisationUserRepository
                        .findByOrganisationIdAndUserId(orgId, user.getId())
                        .orElseThrow(() ->
                                new AccessDeniedException("User not part of organisation")
                        );

        return jwtUtil.generateToken(
                user.getId(),
                orgId,
                orgUser.getOrgRole()
        );
    }

    /**
     * LOGIN = thin wrapper
     */
    @Override
    public String login(LoginRequest request) {
        return authenticate(
                request.email(),
                request.password(),
                request.organisationId()
        );
    }

    /**
     * BOOTSTRAP FLOW
     */
    @Transactional
    @Override
    public String registerOrganisation(RegisterOrgRequest request) {

        if (userRepository.existsByEmail(request.email())) {
            throw new InvalidCredentialException("Email already registered");
        }

        Organisation organisation = organisationRepository.save(
                new Organisation(
                        UUID.randomUUID(),
                        request.organisationName(),
                        OrgPlan.FREE
                )
        );

        User user = userRepository.save(
                new User(
                        UUID.randomUUID(),
                        request.ownerName(),
                        request.email(),
                        passwordEncoder.encode(request.password())
                )
        );

        organisationUserRepository.save(
                new OrganisationUser(
                        UUID.randomUUID(),
                        organisation,
                        user,
                        OrgRole.OWNER
                )
        );

        return jwtUtil.generateToken(
                user.getId(),
                organisation.getId(),
                OrgRole.OWNER
        );
    }



}
