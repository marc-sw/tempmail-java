package io.github.marcsw.tempmail.api;

import io.github.marcsw.tempmail.dto.MessageRes;
import io.github.marcsw.tempmail.dto.MessageShortRes;

import java.util.Arrays;
import java.util.List;

public class MessageEndpoint {

    private final Requester requester;

    public MessageEndpoint(Requester requester) {
        this.requester = requester;
    }

    public List<MessageShortRes> get(int page) {
        return Arrays.asList(requester.request("/messages?page=" + page, "GET", MessageShortRes[].class));
    }

    public List<MessageShortRes> get() {
        return get(1);
    }

    public MessageRes byId(String id) {
        return requester.request("/messages/" + id, "GET", MessageRes.class);
    }
}
