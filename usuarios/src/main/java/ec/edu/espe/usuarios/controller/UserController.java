package ec.edu.espe.usuarios.controller;

import ec.edu.espe.usuarios.dto.request.UserCreateRequest;
import ec.edu.espe.usuarios.dto.response.UserResponse;
import ec.edu.espe.usuarios.services.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")

public class UserController {

     @Autowired //para que se pueda utilizar
     private UserService userService;

     //get trae todo tipo de operaciones

     @GetMapping
     public ResponseEntity<List<UserResponse>> getAllUsers() {

         return ResponseEntity.ok(userService.getUsers());
     }

     @PostMapping //se quito el ("/")
     public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserCreateRequest request) {
         UserResponse response = userService.createUser(request);
         return ResponseEntity.status(HttpStatus.CREATED).body(response);
     }

     //asignar el rol al usuario localhost:8080/api/users/{userId}/roles/{roleId}
     //formato uuid: 8-4-4-4-12
    @PostMapping("/{userId}/roles/{roleId}")
    public ResponseEntity<UserResponse> assignRole(@PathVariable UUID userId, @PathVariable UUID roleId) {
        //UserResponse response = userService.essignRole(userId, roleId);
        return ResponseEntity.ok(userService.essignRole(userId, roleId));
    }


}

