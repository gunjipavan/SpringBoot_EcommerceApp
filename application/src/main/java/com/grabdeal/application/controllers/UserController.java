package com.grabdeal.application.controllers;

import com.grabdeal.application.dto.UserRequest;
import com.grabdeal.application.dto.UserResponse;
import com.grabdeal.application.models.User;
import com.grabdeal.application.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {


    private final UserService userService;

    //Constructor based dependency injection
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getUsers() {
        return new ResponseEntity<>(userService.fetchAllUsers(), HttpStatus.OK);
        //ResponseEntity can be returned as a new instance with argumented constructor
        //we can even control response status and response data like getUser
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable long id) {

        //ResponseEntity can be returned as ok using mapping mechanism via method reference if found else use orElseGet with the help of functional interface(supplier) to supply notfound
        return userService.fetchUser(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/createuser")
    public ResponseEntity<List<UserResponse>> createUser(@RequestBody UserRequest userRequest) {
        userService.addUser(userRequest);
        return ResponseEntity.ok(userService.fetchAllUsers());
        //ResponseEntity can be returned by calling a static method ok
    }

    @PutMapping("/{id}/updateuser")
    public ResponseEntity<String> updateUser(@PathVariable long id, @RequestBody UserRequest userRequest) {
        boolean updateFlag = userService.updateUserInfo(id, userRequest);
        if (!updateFlag)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok("updated successfully");
    }


}
