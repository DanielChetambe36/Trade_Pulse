package org.tradepulse.shop_service;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter

@Builder

public class JwtUserPrincipal {

    private Long id;

    private String email;

    private List<String> roles;

}
