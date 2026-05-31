package com.example.demo.service;

import com.example.demo.dto.PacientDTO;
import com.example.demo.dto.ProgramareDTO;
import com.example.demo.entity.Pacient;
import com.example.demo.mappers.PacientMapper;
import com.example.demo.repository.PacientRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PacientService {

    private final PacientMapper pacientMapper;
    private final PacientRepository pacientRepository;

    public void addPacient(PacientDTO dto){
        Pacient p = pacientMapper.toPacient(dto);
        pacientRepository.save(p);
    }

    public List<PacientDTO> getAllPacienti(){
        return pacientRepository.findAll().stream().map(x->pacientMapper.toDTOPacient(x)).toList();
    }

}
