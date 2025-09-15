package com.NIRDA.Knowledge.Controllers;

import com.NIRDA.Knowledge.Models.User;
import com.NIRDA.Knowledge.Services.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
@Tag(name = "Users", description = "CRUD for users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) { this.userService = userService; }

    @Operation(summary = "List users")
    @GetMapping
    public List<User> getAll() { return userService.getAll(); }

    @Operation(summary = "Get user by id")
    @GetMapping("/{id}")
    public User getById(@Parameter(description = "User ID", required = true) @PathVariable UUID id) {
        return userService.getById(id);
    }

    @Operation(summary = "Create user",
            requestBody = @RequestBody(required = true,
                    content = @Content(schema = @Schema(implementation = User.class))))
    @PostMapping
    public User create(@org.springframework.web.bind.annotation.RequestBody User user) { return userService.create(user); }

    @Operation(summary = "Update user",
            requestBody = @RequestBody(required = true,
                    content = @Content(schema = @Schema(implementation = User.class))))
    @PutMapping("/{id}")
    public User update(@Parameter(description = "User ID", required = true) @PathVariable UUID id, @org.springframework.web.bind.annotation.RequestBody User user) { return userService.update(id, user); }

    @Operation(summary = "Delete user")
    @DeleteMapping("/{id}")
    public void delete(@Parameter(description = "User ID", required = true) @PathVariable UUID id) { userService.delete(id); }
}
