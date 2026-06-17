package io.github.marcsw.tempmail.api;

import io.github.marcsw.tempmail.dto.DomainRes;

import java.util.Arrays;
import java.util.List;

public class DomainEndpoint {

    private final Requester requester;

    public DomainEndpoint(Requester requester) {
        this.requester = requester;
    }

    public List<DomainRes> get(int page) {
        return Arrays.asList(requester.request("/domains?page=" + page, "GET", DomainRes[].class));
    }

    public List<DomainRes> get() {
        return get(1);
    }

    public DomainRes get(String id) {
        return requester.request("/domains/" + id, "GET", DomainRes.class);
    }
}
