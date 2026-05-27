// Q7 - Custom @Query with named parameters for price and category filtering

package com.test.sectionB.q7;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("SELECT p FROM ProductB7 p WHERE p.price < :price AND p.category = :category")
    List<Product> findByCategoryAndMaxPrice(@Param("price") double price,
                                            @Param("category") String category);
}
