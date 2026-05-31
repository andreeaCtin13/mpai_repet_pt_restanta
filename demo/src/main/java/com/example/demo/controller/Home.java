package com.example.demo.controller;

import com.example.demo.dto.PacientDTO;
import com.example.demo.dto.ProgramareDTO;
import com.example.demo.entity.Pacient;
import com.example.demo.entity.Programare;
import com.example.demo.entity.Stare;
import com.example.demo.mappers.PacientMapper;
import com.example.demo.mappers.ProgramareMapper;
import com.example.demo.service.PacientService;
import com.example.demo.service.ProgramareService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class Home {

    private final PacientService pacientService;
    private final PacientMapper pacientMapper;
    private final ProgramareService programareService;

    @GetMapping("/home")
    public String getHome(Model model) {
        List<Pacient> pacienti = pacientService.getAllPacienti().stream().map(x->pacientMapper.toPacient(x)).toList();
        model.addAttribute("pacienti",pacienti);
        // adaug astea aici pt ca trebuie sa existe ca sa mearga formularele de adaugare
        model.addAttribute("programare", new ProgramareDTO());
        model.addAttribute("pacient", new PacientDTO());

        return "/home";
    }

    @PostMapping("/postProgramare")
    public String postProgramare(@ModelAttribute("programare") ProgramareDTO dto) {
        dto.setStare(Stare.SOLICITATA);
        programareService.addProgramare(dto);

        return "redirect:/home";
    }

    @PostMapping("/postPacient")
    public String postPacient(@ModelAttribute("pacient") PacientDTO dto) {
        pacientService.addPacient(dto);
        return "redirect:/home";
    }

    @PostMapping("/updateProgramare")
    public String updateProgramare(@RequestParam Long id, @RequestParam Stare stare) {
        programareService.updateProgramare(id, stare);
        return "redirect:/home";
    }

    @GetMapping("/deleteProgramare/{id}")
    public String deleteProgramare(@PathVariable Long id){
        programareService.deleteProgramare(id);
        return "redirect:/home";
    }
}
