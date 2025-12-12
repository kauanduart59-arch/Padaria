package com.padaria.kauan.dto;

import com.padaria.kauan.role.UserRole;

public record RegisterDTO(String login,
                          String password,
                          UserRole role) {
}
