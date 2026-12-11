package org.example;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "addressesm")
@Data
@NoArgsConstructor
public class Addressm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String street;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Studentp student;

    public Addressm(String city, String street) {
        this.city = city;
        this.street = street;
    }
}
