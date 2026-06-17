package io.github.marcsw.tempmail.api;

import io.github.marcsw.tempmail.Config;
import io.github.marcsw.tempmail.dto.DomainRes;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.List;

public class DomainEndpointTest {


    private final DomainEndpoint endpoint = new DomainEndpoint(new Requester(Config.Test()));

    @Disabled
    @Test
    public void testGet() {
        List<DomainRes> domainRes = endpoint.get();

        Assertions.assertFalse(domainRes.isEmpty());

        domainRes.forEach(System.out::println);
    }

    @Disabled
    @Test
    public void testGetById() {
        String id = "678ee82b6b55ce8d37143328";

        DomainRes res = endpoint.get(id);

        Assertions.assertFalse(res.domain().isEmpty());

        System.out.println(res);
    }
}
