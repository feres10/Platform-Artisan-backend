package com.example.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;
import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "artisans")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Artisan extends User {

    @Column(name = "specialite")
    private String specialite;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.LAZY)
    @JoinTable(
        name = "artisan_services",
        joinColumns = @JoinColumn(name = "artisan_id"),
        inverseJoinColumns = @JoinColumn(name = "service_id")
    )
    @JsonIgnore
    private List<Service> services = new ArrayList<>();

    @OneToMany(mappedBy = "artisan", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<DemandeService> demandes = new ArrayList<>();

    @OneToMany(mappedBy = "artisan", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Avis> avis = new ArrayList<>();

    @Override
    public String getRole() {
        return "ARTISAN";
    }
}
