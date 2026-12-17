package org.tradepulse.order_service;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.List;
import java.util.UUID;

@Getter
@Builder
@AllArgsConstructor
public class AuthenticatedUser {

    private UUID id;

    private String email;

    private String firstName;

    private String lastName;

    private List<String> roles;

}
