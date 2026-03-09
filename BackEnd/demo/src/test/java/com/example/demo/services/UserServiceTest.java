package com.example.demo.services;

import com.example.demo.dto.PersonDTO;
import com.example.demo.dto.UserDTO;
import com.example.demo.entity.Person;
import com.example.demo.entity.User;
import com.example.demo.entity.enums.Role;
import com.example.demo.exceptions.BadRequestException;
import com.example.demo.exceptions.ResourceNotFoundException;
import com.example.demo.fakes.FakePersonRepository;
import com.example.demo.fakes.FakeUserRepository;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.services.impl.UserServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;

public class UserServiceTest {

    private UserServiceImpl service;
    private FakeUserRepository userRepository;
    private FakePersonRepository personRepository;

    private PasswordEncoder passwordEncoder = new PasswordEncoder() {
        @Override
        public String encode(CharSequence rawPassword) {
            return "encoded-" + rawPassword;
        }

        @Override
        public boolean matches(CharSequence rawPassword, String encodedPassword) {
            return encodedPassword.equals("encoded-" + rawPassword);
        }
    };

    @BeforeEach
    void setup() {
        userRepository = new FakeUserRepository();
        personRepository = new FakePersonRepository();
        service = new UserServiceImpl(userRepository, personRepository, passwordEncoder);
    }

    private PersonDTO createPersonDTO() {
        return new PersonDTO(
                null,
                "Homer",
                "Simpson",
                "homerSimpson@blog.com",
                "91245678",
                "1956-05-12"
        );
    }

    private RegisterRequest createRegisterRequest(String username) {
        return new RegisterRequest(
                username,
                "1234",
                createPersonDTO()
        );
    }

    private User saveUser(String username) {
        Person p = new Person();
        p.setFirstName("Homer");
        p.setLastName("Simpson");
        p.setEmail("homerSimpson@blog.com");
        p.setPhone("912345678");
        p.setBirthDay(LocalDate.parse("1956-05-12"));

        Person savedPerson = personRepository.save(p);

        User u = new User();
        u.setUsername(username);
        u.setPassword("encoded-1234");
        u.setRole(Role.USER);
        u.setPerson(savedPerson);

        return userRepository.save(u);
    }

    @Test
    void shouldRegisterRequest() {
        RegisterRequest request = createRegisterRequest("Bart");
        UserDTO result = service.register(request);

        Assertions.assertNotNull(result.id());
        Assertions.assertEquals("Bart", result.username());
    }

    @Test
    void shouldThrowWhenUsernameAlreadyExists() {
        saveUser("Bart");

        RegisterRequest request = createRegisterRequest("Bart");

        Assertions.assertThrows(BadRequestException.class, () -> service.register(request));
    }

    @Test
    void shouldFindUserById() {
        User saved = saveUser("Bart");
        UserDTO found = service.findById(saved.getId());

        Assertions.assertEquals(saved.getId(), found.id());
    }

    @Test
    void shouldThrowWhenUserIdNotFound() {
        Assertions.assertThrows(ResourceNotFoundException.class, () -> service.findById(999L));
    }

    @Test void shouldFindUserByUsername() {
        saveUser("Bart");
        UserDTO found = service.findByUsername("Bart");

        Assertions.assertEquals("Bart", found.username());
    }

    @Test void shouldThrowWhenUsernameNotFoundInFindByUsername() {

        Assertions.assertThrows(ResourceNotFoundException.class,
                () -> service.findByUsername("Lisa"));
    }
}