package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@AllArgsConstructor
@Table(name="pacienti")
@NoArgsConstructor
@Setter
@Getter
@ToString
public class Pacient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NonNull
    private String nume;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "pacient_id")
    private List<Programare> programari;

}
