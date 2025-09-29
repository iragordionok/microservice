package org.example.userservice;

import org.example.userservice.model.User;
import org.example.userservice.repository.UserRepository;
import org.example.userservice.service.impl.UserServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class UserServiceImplUnitTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    @Test
    void testCreateUser() {
        User user = new User(1, "Nick", "nick@gmail.com");
        when(userRepository.save(any())).thenReturn(user);
        User result = userService.createUser(user);
        assertEquals("Nick",result.getName());
    }

    @Test
    void testUpdateUser() {
        User userexist = new User(1, "Nick", "nick@gmail.com");
        when(userRepository.findById(1)).thenReturn(Optional.of(userexist));
        when(userRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));
        User updateuser = userService.update(1, new User(null, "Alex", "alex@gmail.com"));
        assertEquals("Alex",updateuser.getName());

    }

    @Test
    void testDeleteUser() {
        when(userRepository.existsById(1)).thenReturn(true);
        boolean d = userService.deleteUserById(1);
        assertEquals(true,d);
        verify(userRepository).deleteById(1);
    }

}
