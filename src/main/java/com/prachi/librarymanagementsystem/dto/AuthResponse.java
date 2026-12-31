
package com.prachi.librarymanagementsystem.dto;

public record AuthResponse(
        String token,
        String username,
        String role
) {}
