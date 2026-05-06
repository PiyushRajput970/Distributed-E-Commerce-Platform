package com.ecommerce.controller;

import com.ecommerce.DTO.UserRequest;
import com.ecommerce.DTO.UserResponse;
import com.ecommerce.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {


   private final UserService userService;

    @GetMapping
   // @RequestMapping(value = "/api/users" , method = RequestMethod.GET)
    public ResponseEntity<List<UserResponse>> getAllUsers(){

        return new ResponseEntity<>(userService.getAllUsers(), HttpStatus.OK);
       // return ResponseEntity.ok(userService.getAllUsers());

    }

    @PostMapping
    public ResponseEntity<String>createUser(@RequestBody UserRequest userRequest){
        return ResponseEntity.ok(userService.addUser(userRequest));
    }


    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable("id") String id){

       /* User user = userService.getUserById(id);
        if(user == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);

        */
        return userService.getUserById(id).map(ResponseEntity::ok)
                .orElseGet(()->ResponseEntity.notFound().build());

    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateUser(@RequestBody UserRequest userRequest , @PathVariable String id){

            boolean isUpdated = userService.updateUser(userRequest , id);

            if(isUpdated){
                return ResponseEntity.ok("User Updated Successfully");
            }
            return ResponseEntity.notFound().build();

    }


}
