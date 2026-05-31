package com.example.demo.mappers;

import com.example.demo.dto.ProgramareDTO;
import com.example.demo.entity.Pacient;
import com.example.demo.entity.Programare;
import com.example.demo.repository.PacientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProgramareMapper {
    private final PacientRepository pacientRepository;

    public Programare toProgramare (ProgramareDTO dto) {
        Pacient pacient = pacientRepository.findById(dto.getPacientId())
                .orElseThrow();

        return new Programare(dto.getId(),dto.getMedic(),dto.getOra(),dto.getData(),dto.getStare(),pacient);
    }

    public ProgramareDTO toDTOProgramare (Programare p) {
        return new ProgramareDTO(p.getId(),p.getPacient().getId(),p.getMedic(),p.getOra(),p.getData(),p.getStare());
    }
}

