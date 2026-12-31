package com.fsad.skill14.service;

import com.fsad.skill14.model.User;
import com.fsad.skill14.repository.UserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import org.springframework.web.server.ResponseStatusException;

class UserServiceTest {
    private final UserRepository repo = mock(UserRepository.class);
    private final UserService service = new UserService(repo);

    @Test
    void registrationProtectsPasswordsAndSupportsLogin() throws Exception {
        var user = new User();
        user.setUsername("student");
        user.setPassword("test only");
        service.register(user);
        verify(repo).save(user);
        assertNotEquals("test only", user.getPassword());
        assertFalse(new ObjectMapper().valueToTree(user).has("password"));
        when(repo.findByUsername("student")).thenReturn(user);
        assertSame(user, service.login("student", "test only"));
        assertNull(service.login("student", "incorrect"));
        assertNull(service.login("student", null));
    }

    @Test
    void registrationCannotOverwriteAnExistingId() {
        var user = new User();
        user.setId(1L);
        user.setUsername("student");
        user.setPassword("test only");
        assertThrows(ResponseStatusException.class, () -> service.register(user));
        verifyNoInteractions(repo);
    }
}
