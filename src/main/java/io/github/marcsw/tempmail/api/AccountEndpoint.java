package io.github.marcsw.tempmail.api;

import io.github.marcsw.tempmail.dto.AccountReq;
import io.github.marcsw.tempmail.dto.AccountRes;
import io.github.marcsw.tempmail.dto.AuthRes;

public class AccountEndpoint {

    private final Requester requester;

    public AccountEndpoint(Requester requester) {
        this.requester = requester;
    }

    public AccountRes register(AccountReq account) {
        return requester.request("/accounts", "POST", account, AccountRes.class);
    }

    public AuthRes login(AccountReq account) {
        return requester.request("/token", "POST", account, AuthRes.class);
    }

    public AccountRes byId(String id) {
        return requester.request("/accounts/" + id, "GET", AccountRes.class);
    }

    public AccountRes me() {
        return requester.request("/me", "GET", AccountRes.class);
    }
}
