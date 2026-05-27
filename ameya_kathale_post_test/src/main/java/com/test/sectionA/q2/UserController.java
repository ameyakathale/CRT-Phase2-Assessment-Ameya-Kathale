// Q2 - Fix: ResponseEntity was missing the body (user object)

package com.test.sectionA.q2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService service;

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        User u = service.findById(id);
        // Bug was: new ResponseEntity<>(HttpStatus.OK) — body was missing
        return ResponseEntity.ok(u);
    }
}
