package com.example.demo.repositories;

import com.example.demo.Entities.Chambre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ChambreRepositpry extends JpaRepository<Chambre,Long> {

}
