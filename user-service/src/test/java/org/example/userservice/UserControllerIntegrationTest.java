package org.example.userservice;

import org.example.userservice.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestPropertySource(locations = "classpath:application-test.properties")
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class UserControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    private TestRestTemplate authRestTemplate;
    private User user;

    @BeforeEach
    void setup() {
        authRestTemplate = restTemplate.withBasicAuth("admin", "admin");
        user = new User(null, "Nick", "nick@example.com");
    }

    @Test
    void testCreateUser() {
        ResponseEntity<User> response = authRestTemplate.postForEntity("/users", user, User.class);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody().getId());
    }

    @Test
    void testGetUserNotFound() {
        ResponseEntity<User> response = authRestTemplate.getForEntity("/users/999", User.class);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void testUpdateUser() {
        User created = authRestTemplate.postForObject("/users", user, User.class);
        assertNotNull(created);

        created.setName("Updated");
        authRestTemplate.put("/users/" + created.getId(), created);

        User updated = authRestTemplate.getForObject("/users/" + created.getId(), User.class);
        assertEquals("Updated", updated.getName());
    }

    @Test
    void testDeleteUser() {
        User created = authRestTemplate.postForObject("/users", user, User.class);
        assertNotNull(created);

        authRestTemplate.delete("/users/" + created.getId());

        ResponseEntity<User> response = authRestTemplate.getForEntity("/users/" + created.getId(), User.class);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}