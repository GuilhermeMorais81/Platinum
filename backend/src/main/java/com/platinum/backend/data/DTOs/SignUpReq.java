package com.platinum.backend.data.DTOs;

public record SignUpReq(String name, String password, String email, String cpf, String phoneNumber) {
}
