
package com.hotel.hotelbooking.user.dto;

public record RegisterRequest(
        String fullName,
        String email,
        String password
) {}

