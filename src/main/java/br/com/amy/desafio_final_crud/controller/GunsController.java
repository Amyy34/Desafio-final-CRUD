package br.com.amy.desafio_final_crud.controller;

import br.com.amy.desafio_final_crud.model.Gun;
import br.com.amy.desafio_final_crud.model.request.PostGunRequest;
import br.com.amy.desafio_final_crud.model.service.GunService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/guns")
public class GunsController {

    private final GunService service;

    public GunsController(GunService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void save(@Valid @RequestBody PostGunRequest request) {
        Gun gun = Gun.from(request);
        service.save(gun);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void deleteById(@PathVariable int id) {
        service.deleteById(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void update(@PathVariable int id, @Valid @RequestBody PostGunRequest request) {
        Gun gun = Gun.from(request);
        service.update(id, gun);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Gun findById(@PathVariable int id) {
        return service.findById(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Gun> findAll() {
        return service.findAll();
    }

    @GetMapping("/paginated")
    @ResponseStatus(HttpStatus.OK)
    public Page<Gun> findPaginated(@RequestParam int page, @RequestParam int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        return service.findAllPaginated(pageRequest);
    }
}
