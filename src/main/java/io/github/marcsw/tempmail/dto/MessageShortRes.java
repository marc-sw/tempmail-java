package io.github.marcsw.tempmail.dto;

import java.util.List;

public record MessageShortRes(
        String id,
        String accountId,
        String msgid,
        From from,
        List<To> to,
        String subject,
        String intro,
        boolean seen,
        boolean isDeleted,
        boolean hasAttachments,
        Integer size,
        String downloadUrl,
        String createdAt,
        String updatedAt) {
}
