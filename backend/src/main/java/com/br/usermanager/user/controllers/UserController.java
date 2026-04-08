package com.br.usermanager.user.controllers;

import com.br.usermanager.logging.AuditLogger;
import com.br.usermanager.user.interfaces.UserService;
import com.br.usermanager.user.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // CREATE
    @PostMapping
    public User createUser(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String password
    ) {
        User user = userService.registerUser(name, email, password);

        // LOG DE AUDITORIA - CREATE
        AuditLogger.log("Usuário criado: ID=" + user.getId() + ", email=" + user.getEmail());

        return user;
    }

    // READ ALL
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable UUID id) {
        return userService.getUserById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public User updateUser(
            @PathVariable UUID id,
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String password
    ) {
        User user = userService.updateUser(id, name, email, password);

        // LOG DE AUDITORIA - UPDATE
        AuditLogger.log("Usuário atualizado: ID=" + id);

        return user;
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable UUID id) {

        userService.deleteUser(id);

        // LOG DE AUDITORIA - DELETE
        AuditLogger.log("Usuário excluído: ID=" + id);
    }
}
   
