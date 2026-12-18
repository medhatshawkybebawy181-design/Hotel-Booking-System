
package com.hotel.hotelbooking.user.dto;

public record AuthResponse(
        String token,
        String fullName,
        String email
) {}

