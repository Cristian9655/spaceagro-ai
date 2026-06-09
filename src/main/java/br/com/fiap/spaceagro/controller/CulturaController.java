package br.com.fiap.spaceagro.controller;

import br.com.fiap.spaceagro.entity.Cultura;
import br.com.fiap.spaceagro.service.CulturaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/culturas")
public class CulturaController {

    @Autowired
    private CulturaService service;

    @PostMapping
    public Cultura create(@Valid @RequestBody Cultura cultura) {
        return service.create(cultura);
    }

    @GetMapping
    public List<Cultura> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Cultura findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Cultura update(@PathVariable Long id,
                          @Valid @RequestBody Cultura cultura) {

        return service.update(id, cultura);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}