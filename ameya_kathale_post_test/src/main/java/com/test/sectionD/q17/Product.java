// Q17 - Product entity (sectionD)

package com.test.sectionD.q17;

import jakarta.persistence.*;

@Entity(name = "ProductD17")
@Table(name = "product_d17")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
