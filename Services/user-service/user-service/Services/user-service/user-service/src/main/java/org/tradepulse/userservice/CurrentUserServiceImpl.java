package org.tradepulse.userservice;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.tradepulse.userservice.User;
import org.tradepulse.userservice.ResourceNotFoundException;
import org.tradepulse.userservice.UserRepository;

@Service
@RequiredArgsConstructor
public class CurrentUserServiceImpl
        implements CurrentUserService {

    private final UserRepository userRepository;

    @Override
    public User getCurrentUser() {

        String email = getCurrentUsername();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Authenticated user not found"));

    }

    @Override
    public String getCurrentUsername() {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        if (authentication == null
                || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {

            throw new ResourceNotFoundException(
                    "No authenticated user");

        }

        return authentication.getName();

    }

    @Override
    public java.util.UUID getCurrentUserId() {

        return getCurrentUser().getId();

    }

}
