package com.kosmigen.kosmiflow.admin;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.web.client.RestClient;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class HelloControllerTest {
    @LocalServerPort
    int port;

    private RestClient client;

    @BeforeEach
    void setUp() {
        client = RestClient.create("http://localhost:" + port);
    }

    @Test
    void testHello() {
        String body = client.get().uri("/").retrieve().body(String.class);

        assertThat(body).isEqualTo("Hello World!");
    }

    @Test
    void testCalc() {
        String body = client.get().uri("/calc?left={left}&right={right}", 100, 200)
                .retrieve()
                .body(String.class);

        assertThat(JsonPath.<Integer>read(body, "$.left")).isEqualTo(100);
        assertThat(JsonPath.<Integer>read(body, "$.right")).isEqualTo(200);
        assertThat(JsonPath.<Integer>read(body, "$.answer")).isEqualTo(300);
    }
}
