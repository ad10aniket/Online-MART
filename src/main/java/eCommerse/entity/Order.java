<<<<<<< Updated upstream
//package eCommerse.entity;
//
//
//import jakarta.persistence.*;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.NotNull;
//import lombok.*;
//
//@Entity
//@Table(name = "order")
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@ToString(onlyExplicitlyIncluded = true)
//public class Order {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @ToString.Include
//    private int orderId;
//
//    @NotBlank
//    private String orderDate;
//
//    @NotBlank
//    private double totalAmount;
//
//    @OneToMany
//    @NotNull
//    private Product product;
//
//
//}
=======
package eCommerse.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(onlyExplicitlyIncluded = true)
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @ToString.Include
    private int orderId;

    @NotNull
    private String orderDate;

    @NotNull
    private Double totalAmount;

    @ManyToOne
    @JoinColumn(name = "productId", nullable = false)
    private Product product;
}
>>>>>>> Stashed changes
