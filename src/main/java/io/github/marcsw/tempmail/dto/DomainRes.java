package io.github.marcsw.tempmail.dto;

import java.time.OffsetDateTime;

public record DomainRes(
        String id,
        String domain,
        boolean isActive,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt
) {
}
