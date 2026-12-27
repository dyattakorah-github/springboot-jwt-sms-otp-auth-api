package com.dyattakorah.phoneauth.dto;

public record RegisterRequest(
        String fullName,
        String phoneNumber,
        String password
) { }
