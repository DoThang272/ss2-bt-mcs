package re.edu.bt3ss2inventoryservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "products")
public class Products {
    @Id
    private Long id;
    private String name;
    private Integer stock;
}