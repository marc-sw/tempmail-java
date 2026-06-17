package io.github.marcsw.tempmail.api;

import io.github.marcsw.tempmail.Config;

public class TempMailApi {

    private final AccountEndpoint accountEndpoint;
    private final DomainEndpoint domainEndpoint;

    public TempMailApi(Requester requester) {
        this.accountEndpoint = new AccountEndpoint(requester);
        this.domainEndpoint = new DomainEndpoint(requester);
    }

    public TempMailApi() {
        this(new Requester(Config.Default()));
    }

    public AccountEndpoint accounts() {
        return accountEndpoint;
    }

    public DomainEndpoint domains() {
        return domainEndpoint;
    }
}
