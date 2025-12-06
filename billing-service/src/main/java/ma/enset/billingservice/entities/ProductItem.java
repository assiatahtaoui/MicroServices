package ma.enset.billingservice.entities;

import jakarta.persistence.*;
import ma.enset.billingservice.model.Product;

@Entity
public class ProcuctItem {
    @Id @GeneratedValue
    private Long Id;
    private Long ProcuctId;
    private int quantity;
    private double price;
    @ManyToOne
    private Bill bill;

    @Transient
    private Product product;
}
