// Q17 - ProductRepository (sectionD)

package com.test.sectionD.q17;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository("productRepositoryD")
public interface ProductRepository extends JpaRepository<Product, Long> {
}
