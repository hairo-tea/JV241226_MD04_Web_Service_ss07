package ra.session07.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "products")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Double price;
    private String description;
    private Integer stock;
    //+ id (Long) : mã sản phẩm .
    //+ name (String) : tên sản phẩm .
    //+ price (Double) : giá sản phẩm .
    //+ description (String) : mô tả cho sản phẩm .
    //+ stock (Integer) : số lượng tồn kho .
}
