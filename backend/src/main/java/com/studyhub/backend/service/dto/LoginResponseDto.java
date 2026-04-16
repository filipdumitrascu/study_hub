package com.studyhub.backend.service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

// Response DTO = what backend sends
public class LoginResponseDto {
    @JsonProperty("access_token")
    private String token;

    @JsonProperty("token_type")
    private String type = "Bearer";

    @JsonProperty("expires_in")
    private long expire;

    public LoginResponseDto() {
    }

    public LoginResponseDto(String token, String type, long expire) {
        this.token = token;
        this.type = type;
        this.expire = expire;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public long getExpire() {
        return expire;
    }

    public void setExpire(long expire) {
        this.expire = expire;
    }
}
