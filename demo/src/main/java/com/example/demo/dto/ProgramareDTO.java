package com.example.demo.dto;

import com.example.demo.entity.Stare;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;


@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class ProgramareDTO {
    private Long id;

    private Long pacientId;

    private String medic;

    private String ora;

    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private Date data;

    private Stare stare;
}
