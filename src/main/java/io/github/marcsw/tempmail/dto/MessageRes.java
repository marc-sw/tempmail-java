package io.github.marcsw.tempmail.dto;

import java.util.List;

public record MessageRes(String id, String accountId, String msgid, From from, List<To> to, List<Object> cc, List<Object> bcc, String subject, Boolean seen, Boolean flagged, Boolean isDeleted, List<Object> verifications, Boolean retention, String retentionDate, String text, List<String> html, Boolean hasAttachments, List<Object> attachments, Integer size, String downloadUrl, String createdAt, String updatedAt) {}