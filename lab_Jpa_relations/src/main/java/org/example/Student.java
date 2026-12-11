package org.example;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

@Entity
@Table(name = "students")
@Data
@ToString
@NoArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @OneToOne(cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
    @JoinColumn(name = "address_id", referencedColumnName = "id", unique = true)
    private Address address;




    public Student(String fullName, Address address) {
        this.fullName = fullName;
        setAddress(address);
    }

    public Address getAddress() {
        return address;
    }

    // Helper method keeps both sides of a bidirectional association in sync
    public void setAddress(Address address) {
        this.address = address;
        if (address != null && address.getStudent() != this) {
            address.setStudent(this);
        }
    }
}