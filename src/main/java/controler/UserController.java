package controler;

import model.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @PostMapping
    public ResponseEntity<User> create(@RequestBody User user) {
        user.setId(17L);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<User>> getAll() {
        // Создаем объект через конструктор, который мы написали вручную
        User stubUser = new User(1L, "Olexii", "Kucheryavenko", "9274929@stud.op.edu.ua", "0685220299");
        return ResponseEntity.ok(Collections.singletonList(stubUser));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return ResponseEntity.noContent().build();
    }
}