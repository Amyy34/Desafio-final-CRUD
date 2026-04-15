package br.com.amy.desafio_final_crud.model.service;

import br.com.amy.desafio_final_crud.model.Gun;
import br.com.amy.desafio_final_crud.model.repository.GunRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class GunService {

    private final GunRepository repository;

    public void save(Gun gun){
        repository.save(gun);
    }

    public void deleteById(int id){
        repository.deleteById(id);
    }

    public void update(int id, Gun gun){
        Gun existente = findById(id);

        existente.setName(gun.getName());
        existente.setWeight(gun.getWeight());
        existente.setCaliber(gun.getCaliber());
        existente.setSize(gun.getSize());
        existente.setAutomatic(gun.isAutomatic());

        repository.save(existente);
    }

    public Gun findById(int id){
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Arma não encontrada"));
    }

    public List<Gun> findAll(){
        return repository.findAll();
    }

    public Page<Gun> findAllPaginated(PageRequest pageRequest){
        return repository.findAll(pageRequest);
    }

}
