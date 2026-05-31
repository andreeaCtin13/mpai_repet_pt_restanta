package com.example.demo.dto;

import com.example.demo.entity.Programare;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class PacientDTO {
    private Long id; // IN DTO PASTREZ DOAR CHEIA SI AM GRIJA IN MAPPER SA SALVEZ FULL PACIENTUL
    private String nume;
    List<Programare> programari;
}
