package com.ecommerce.app;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
// Annotation này chức năng tương tự @Autowired và dùng constructor
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

/*
//Contructor
    public UserController(UserService userService) {
        this.userService = userService;
    }
*/

    @GetMapping("/api/users")
    public List<User> getUsers() {
        return userService.fetchAllUsers();
    }

    @PostMapping("/api/users")
    public String createUser(@RequestBody User user) {
        userService.addUser(user);
        return "User created successfully";
    }
}
