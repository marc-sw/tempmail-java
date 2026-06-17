package io.github.marcsw.tempmail.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record AccountReq(
        @JsonProperty("address")
        String email,
        @JsonProperty("password")
        String password) {
}
