package com.example.demo.mappers;

import com.example.demo.dto.PacientDTO;
import com.example.demo.entity.Pacient;
import org.springframework.stereotype.Component;

@Component
public class PacientMapper {
    public Pacient toPacient(PacientDTO dto) {
        return new Pacient(dto.getId(), dto.getNume(),dto.getProgramari());
    }

    public PacientDTO toDTOPacient(Pacient p) {
        return new PacientDTO(p.getId(),p.getNume(),p.getProgramari());
    }
}
