package br.com.amy.desafio_final_crud.model.repository;

import br.com.amy.desafio_final_crud.model.Gun;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GunRepository extends JpaRepository<Gun, Integer> {
}
