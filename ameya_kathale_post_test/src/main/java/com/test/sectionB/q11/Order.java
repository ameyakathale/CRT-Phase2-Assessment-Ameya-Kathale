// Q11 - Order entity with lazy-loaded items (common N+1 scenario)

package com.test.sectionB.q11;

import jakarta.persistence.*;
import java.util.List;

@Entity(name = "CustomerOrder")
@Table(name = "customer_order")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "order", fetch = FetchType.LAZY)
    private List<Item> items;

    public Long getId() { return id; }
    public List<Item> getItems() { return items; }
    public void setItems(List<Item> items) { this.items = items; }
}
