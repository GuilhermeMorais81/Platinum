package com.platinum.backend.data.DTOs;

import com.platinum.backend.data.projections.LogInProjection;

public record LoginRes(int id, String name) {
    public LoginRes(LogInProjection logInProj) {
        this(logInProj.getId(), logInProj.getName());
    }
}
