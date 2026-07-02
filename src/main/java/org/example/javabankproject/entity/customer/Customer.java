package org.example.javabankproject.entity.customer;

import jakarta.persistence.*;
import lombok.*;

@Entity(name = "customer_tbl")
@Getter
@Setter
@ToString
@RequiredArgsConstructor
@AllArgsConstructor
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false,unique = true)
    private String username;
    @Column(nullable = false,unique = true)
    private String email;
    private String password;
    @Column(nullable = false)
    private Double balance;
}
