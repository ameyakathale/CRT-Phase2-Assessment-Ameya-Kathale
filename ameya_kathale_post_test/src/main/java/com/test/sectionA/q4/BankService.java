// Q4 - @Transactional ensures both saves happen together or not at all

package com.test.sectionA.q4;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BankService {

    @Autowired
    private AccountRepository repo;

    /*
     * Without @Transactional: if repo.save(from) succeeds but repo.save(to) fails,
     * money leaves one account but never reaches the other — data is corrupted.
     * @Transactional rolls back both saves if anything goes wrong.
     */
    @Transactional
    public void transfer(Long fromId, Long toId, double amount) {
        Account from = repo.findById(fromId).orElseThrow();
        Account to = repo.findById(toId).orElseThrow();
        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
        repo.save(from);
        repo.save(to);
    }
}
