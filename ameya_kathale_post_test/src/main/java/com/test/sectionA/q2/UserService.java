// Q2 - UserService stub

package com.test.sectionA.q2;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    public User findById(Long id) {
        User u = new User();
        u.setId(id);
        u.setName("Test User");
        return u;
    }
}
