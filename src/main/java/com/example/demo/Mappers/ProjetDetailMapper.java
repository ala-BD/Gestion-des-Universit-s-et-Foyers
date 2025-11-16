package com.example.demo.Mappers;

import com.example.demo.DTO.ProjetDetailDTO;
import com.example.demo.Entities.ProjetDetail;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

import java.time.format.DateTimeFormatter;

@Mapper(componentModel = "spring")
public interface ProjetDetailMapper {

    ProjetDetailMapper INSTANCE = Mappers.getMapper(ProjetDetailMapper.class);

    @Mapping(target = "dateDebut", source = "dateDebut", dateFormat = "dd/MM/yyyy")
    ProjetDetailDTO toDTO(ProjetDetail projetDetail);

    @InheritInverseConfiguration
    ProjetDetail toEntity(ProjetDetailDTO projetDetailDTO);
}
