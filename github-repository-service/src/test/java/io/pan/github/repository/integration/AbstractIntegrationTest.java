package io.pan.github.repository.integration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.wiremock.spring.ConfigureWireMock;
import org.wiremock.spring.EnableWireMock;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@EnableWireMock({
        @ConfigureWireMock(
                filesUnderClasspath = "wiremock",
                baseUrlProperties = "github.api.url"
        )
})
public abstract class AbstractIntegrationTest {

    @Autowired
    protected WebTestClient webTestClient;

}
