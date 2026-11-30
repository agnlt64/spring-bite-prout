package fr.cours.troc.user;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService users;

    UserController(UserService users) {
        this.users = users;
    }

    @GetMapping
    public List<User> getUsers() {
        return users.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> findById(@PathVariable Long id) {
        User user = users.findById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody UserRequest user) {
        User newUser = new User();
        newUser.setName(user.name());
        User saved = users.create(newUser);
        return ResponseEntity.created(URI.create("/users/" + saved.getId())).body(saved);
    }

    @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        User user = users.findById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        users.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> modifyUser(@PathVariable Long id, @RequestBody UserRequest user) {
        User existingUser = users.findById(id);
        if (existingUser == null) {
            return ResponseEntity.notFound().build();
        }
        existingUser.setId(id);
        existingUser.setName(user.name());
        return ResponseEntity.ok(existingUser);
    }
}
