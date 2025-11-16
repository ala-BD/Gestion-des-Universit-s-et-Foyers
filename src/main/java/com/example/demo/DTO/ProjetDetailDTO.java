package com.example.demo.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProjetDetailDTO {
    private String description;
    private String technolgie;
    private String dateDebut; // format "dd/MM/yyyy"
}
