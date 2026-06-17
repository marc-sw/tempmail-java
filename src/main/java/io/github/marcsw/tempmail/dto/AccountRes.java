package io.github.marcsw.tempmail.dto;

import java.time.OffsetDateTime;

public record AccountRes(
        String id,
        String address,
        int quota,
        int used,
        boolean isDisabled,
        boolean isDeleted,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt,
        OffsetDateTime retentionAt) {
}
