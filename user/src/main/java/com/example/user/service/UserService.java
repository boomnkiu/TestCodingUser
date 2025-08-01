package com.example.user.service;

import com.example.user.controller.request.CreateUserRequest;
import com.example.user.service.model.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class UserService {

    private final List<User> users = new ArrayList<>();

    public UserService() {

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
        users.add(user3);
    }

    public List<User> getAllUser() {
        return users;
    }

    public User getUserById(int id) {
        return users.stream()
                .filter(user -> user.getId() == id)
                .findFirst()
                .orElse(null);
    }


    public User createUser(CreateUserRequest request) {
        User user = new User();
        user.setId(4);
        user.setUsername(request.getUsername());
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setWebsite(request.getWebsite());
        users.add(user);

        return user;
    }

    public User updateUser(CreateUserRequest request, User user) {
        user.setUsername(request.getUsername());
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setWebsite(request.getWebsite());
        //User.Update(user); assume we are updated
        return user;
    }

    public void deleteUser(User user) {
        // User.Delete(user) assume we are delete
    }


}
