package Test.com.example.test.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(length = 2000)
    private String shortDescription;

    @Column(length = 4000)
    private String description;

    private double price;

    private String imageUrl;

    private String category;

    private boolean onSale;

    public double getDisplayPrice() {
        return price;
    }
}
