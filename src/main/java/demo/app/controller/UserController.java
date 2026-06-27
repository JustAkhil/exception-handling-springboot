package demo.app.controller;

import demo.app.model.User;
import demo.app.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/user")
public class UserController {
    private UserService userService = new UserService();

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User createdUser = userService.createUser(user);
        //return ResponseEntity.status(HttpStatus.CREATED).body("User Created");
        return new ResponseEntity<>(createdUser, HttpStatus.OK);
    }

    @PutMapping
    private ResponseEntity<User> updateUser(@RequestBody User user) {
        User updated = userService.updateUser(user);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<String> deleteUser(@PathVariable int id) {
        boolean deleted = userService.deleteUser(id);
        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok("User Deleted");
    }

    @GetMapping
    public List<User> getAllUser() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable int id) {
        User user = userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }

    @GetMapping("/{userId}/orders/{orderId}")
    public ResponseEntity<User> getUserOrder(
            @PathVariable("userId") int id,
            @PathVariable(required = false) int orderId
    ) {
        System.out.println(orderId);
        User user = userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }

    @GetMapping("/search")
    public ResponseEntity<List<User>> searchUser(
            @RequestParam(defaultValue = "name", required = false) String name,
            @RequestParam(defaultValue = "email", required = false) String email
    ) {
        List<User> searchedUser = userService.searchUser(name, email);
        if (searchedUser.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(userService.searchUser(name,email));
    }

    @GetMapping("/info/{id}")
    private String getInfo(
            @RequestHeader("User-Agent") String userAgent,
            @PathVariable int id,
            @RequestParam String name
    ) {
        return "User-Agent: " + userAgent + " : " + " id: " + id + " : " + " name: " + name;
    }
}
