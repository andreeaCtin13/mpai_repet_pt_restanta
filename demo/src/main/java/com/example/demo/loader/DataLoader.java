package com.example.demo.loader;

import com.example.demo.dto.PacientDTO;
import com.example.demo.dto.ProgramareDTO;
import com.example.demo.entity.Pacient;
import com.example.demo.entity.Programare;
import com.example.demo.mappers.PacientMapper;
import com.example.demo.mappers.ProgramareMapper;
import com.example.demo.repository.PacientRepository;
import com.example.demo.service.PacientService;
import com.example.demo.service.ProgramareService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final PacientMapper pacientMapper;
    private final PacientService pacientService;

    private final ProgramareMapper programareMapper;
    private final ProgramareService programareService;

    private final ObjectMapper objectMapper;

    @Override
    public void run(String... args) throws Exception {
        Resource resource = new ClassPathResource("data/pacienti");

        List<PacientDTO> entities = objectMapper.readValue(resource.getInputStream(), new TypeReference<List<PacientDTO>>() {});

        for (PacientDTO pacientDTO:entities) {
            pacientService.addPacient(pacientDTO);
        }
    }
}
