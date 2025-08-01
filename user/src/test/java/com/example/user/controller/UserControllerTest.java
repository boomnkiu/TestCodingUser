package com.example.user.controller;

import com.example.user.service.UserService;
import com.example.user.service.model.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserControllerTest {

    @InjectMocks
    private UserController userController;

    @Mock
    private UserService userService;


    @Test
    public void getAllUser_shouldReturnOk() {

        List<User> users = new ArrayList<>();

        User user1 = new User();
        user1.setId(1);
        user1.setUsername("Bret");
        user1.setName("Leanne Graham");
        user1.setEmail("Sincere@april.biz");
        user1.setPhone("1-770-736-8031 x56442");
        user1.setWebsite("hildegard.org");

        User user2 = new User();
        user2.setId(1);
        user2.setUsername("Antonette");
        user2.setEmail("Shanna@melissa.tv");
        user2.setName("Ervin Howell");
        user2.setPhone("1-770-736-803122");
        user2.setWebsite("facebook.com");

        User user3 = new User();
        user3.setId(2);
        user3.setUsername("Samantha");
        user3.setEmail("Nathan@yesenia.net");
        user3.setName("Eric Howell");
        user3.setPhone("1-770-736-803333");
        user3.setWebsite("google.com");

        users.add(user1);
        users.add(user2);

        when(userService.getAllUser()).thenReturn(users);

        var responseEntity = userController.getAllUser();
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
    }


    @Test
    public void getUserByUserId_shouldReturnOk() {

        User user1 = new User();
        user1.setId(1);
        user1.setUsername("Bret");
        user1.setName("Leanne Graham");
        user1.setEmail("Sincere@april.biz");
        user1.setPhone("1-770-736-8031 x56442");
        user1.setWebsite("hildegard.org");
        when(userService.getUserById(1)).thenReturn(user1);

        var responseEntity = userController.getUserByUserId(1);
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
    }

    @Test
    public void getUserByUserId_shouldReturnBadRequest() {
        var responseEntity = userController.getUserByUserId(null);
        assertEquals(HttpStatus.BAD_REQUEST, responseEntity.getStatusCode());
    }
}
