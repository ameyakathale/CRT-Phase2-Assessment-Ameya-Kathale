// Q11 - N+1 problem fix using JOIN FETCH

package com.test.sectionB.q11;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // Loads orders AND items in one query — no N+1
    @Query("SELECT o FROM CustomerOrder o JOIN FETCH o.items")
    List<Order> findAllWithItems();
}
