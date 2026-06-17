package io.github.marcsw.tempmail.api;

import io.github.marcsw.tempmail.Config;
import io.github.marcsw.tempmail.dto.MessageRes;
import io.github.marcsw.tempmail.dto.MessageShortRes;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.List;


public class MessageEndpointTest {

    private final Config config = Config.Test();
    private final Requester requester = new Requester(config);
    private final MessageEndpoint endpoint = new MessageEndpoint(requester);

    @Disabled
    @Test
    public void testGet() {
        List<MessageShortRes> res = endpoint.get();
        Assertions.assertFalse(res.isEmpty());
    }

    @Test
    public void testById() {
        String id = "6a314a7abf24ab80a7826ba1";

        MessageRes res = endpoint.byId(id);

        Assertions.assertFalse(res.id().isEmpty());
    }
}
