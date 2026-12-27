package com.dyattakorah.phoneauth.dto;

public record VerifyOtpRequest(String phoneNumber, String verificationCode) {
}
