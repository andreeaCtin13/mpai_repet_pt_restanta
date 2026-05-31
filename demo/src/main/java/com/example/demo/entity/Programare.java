package com.example.demo.entity;

import com.example.demo.entity.Pacient;
import com.example.demo.entity.Stare;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Entity
@Table(name="programari")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Programare {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String medic;

    private String ora;

    @JsonProperty("zi")
    @JsonFormat(pattern = "dd/MM/yyyy")
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private Date data;

    @Enumerated(EnumType.STRING)
    private Stare stare;

    @ManyToOne
    @JoinColumn(name = "pacient_id")
    private Pacient pacient;
}