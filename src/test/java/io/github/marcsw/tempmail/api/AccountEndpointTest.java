package io.github.marcsw.tempmail.api;

import io.github.marcsw.tempmail.Config;
import io.github.marcsw.tempmail.dto.AccountReq;
import io.github.marcsw.tempmail.dto.AccountRes;
import io.github.marcsw.tempmail.dto.AuthRes;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

public class AccountEndpointTest {

    private final Config config = Config.Test();
    private final Requester requester = new Requester(config);
    private final AccountEndpoint endpoint = new AccountEndpoint(requester);


    @Disabled
    @Test
    public void testRegisterAccount() {
        AccountReq req = new AccountReq("asdksa91s@oakon.com", "askd901asd");
        AccountRes res = endpoint.register(req);

        Assertions.assertFalse(res.isDisabled() || res.isDeleted());
    }


    @Disabled
    @Test
    public void testLoginAccount() {
        AccountEndpoint endpoint = new AccountEndpoint(requester);
        AccountReq req = new AccountReq("asdksa91s@oakon.com", "askd901asd");

        AuthRes res = endpoint.login(req);

        Assertions.assertFalse(res.token().isEmpty());
    }

    @Disabled
    @Test
    public void testGetById() {
        String id = "6a3130f93b26a52319448207";
        requester.setAuthToken(config.authToken());
        AccountEndpoint endpoint = new AccountEndpoint(requester);

        AccountRes res = endpoint.byId(id);

        Assertions.assertFalse(res.isDisabled() || res.isDeleted());
    }

    @Disabled
    @Test
    public void testMe() {
        requester.setAuthToken(config.authToken());
        AccountEndpoint endpoint = new AccountEndpoint(requester);

        AccountRes res = endpoint.me();

        Assertions.assertFalse(res.isDisabled() || res.isDeleted());
    }
}
