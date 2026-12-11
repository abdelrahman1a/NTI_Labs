package org.example;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "studentsp")
@Getter
@Setter
@NoArgsConstructor
@ToString(exclude = "addresses")
public class Studentp {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Addressm> addresses = new ArrayList<>();

    public Studentp(String fullName) {
        this.fullName = fullName;
    }

    public void addAddress(Addressm address) {
        if (address == null) return;
        addresses.add(address);
        if (address.getStudent() != this) {
            address.setStudent(this);
        }
    }

    public void removeAddress(Addressm address) {
        if (address == null) return;
        addresses.remove(address);
        if (address.getStudent() == this) {
            address.setStudent(null);
        }
    }
}
