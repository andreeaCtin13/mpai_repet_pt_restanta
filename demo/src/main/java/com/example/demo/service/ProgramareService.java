package com.example.demo.service;

import com.example.demo.dto.PacientDTO;
import com.example.demo.dto.ProgramareDTO;
import com.example.demo.entity.Pacient;
import com.example.demo.entity.Programare;
import com.example.demo.entity.Stare;
import com.example.demo.mappers.ProgramareMapper;
import com.example.demo.repository.PacientRepository;
import com.example.demo.repository.ProgramareRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProgramareService {

    private final ProgramareMapper programareMapper;
    private final ProgramareRepository programareRepository;
    private final PacientRepository pacientRepository;

    public void addProgramare(ProgramareDTO dto){
        Programare p = programareMapper.toProgramare(dto);
        programareRepository.save(p);
    }

    public List<ProgramareDTO> getAllProgramari(){
        return programareRepository.findAll().stream().map(x->programareMapper.toDTOProgramare(x)).toList();
    }

    public void updateProgramare(Long id, Stare stare) {
        // daca nu pui or else throw el o sa iti fac optional;
        Programare programare = programareRepository.findById(id).orElseThrow();
//      Daca era cu optional in fata:
//        if(programare.isPresent()) {
//            programare.get().setStare(stare);
//        }
        programare.setStare(stare);
        programareRepository.save(programare);
    }

    public void deleteProgramare(Long id){
        programareRepository.deleteById(id);
    }
}
