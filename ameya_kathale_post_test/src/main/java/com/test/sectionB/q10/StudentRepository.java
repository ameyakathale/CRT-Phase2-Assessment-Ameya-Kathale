// Q10 - Spring Data JPA derived query methods (no @Query needed)

package com.test.sectionB.q10;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    // (a) Find by city
    List<Student> findByCity(String city);

    // (b) Find by name AND city
    List<Student> findByNameAndCity(String name, String city);

    // (c) Find by email containing a keyword (case-sensitive partial match)
    List<Student> findByEmailContaining(String keyword);

    // (d) Count how many students are in a city
    long countByCity(String city);
}
