// Q17 - ProductService (the class being tested)

package com.test.sectionD.q17;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service("productServiceD")
public class ProductService {

    @Autowired
    @Qualifier("productRepositoryD")
    private ProductRepository repo;

    public Product getById(Long id) {
        return repo.findById(id).orElseThrow();
    }
}
