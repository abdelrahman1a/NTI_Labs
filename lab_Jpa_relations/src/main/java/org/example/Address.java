package org.example;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "addresses")
@Data
@ToString(exclude = "student")
@NoArgsConstructor
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String street;

  //   Optional bidirectional back-reference (inverse side)
    @OneToOne(mappedBy = "address", fetch = FetchType.LAZY)
    private Student student;

    public Address(String city, String street) {
        this.city = city;
        this.street = street;
    }
}