package br.com.fiap.spaceagro.controller;

import br.com.fiap.spaceagro.entity.Fazenda;
import br.com.fiap.spaceagro.service.FazendaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fazendas")
public class FazendaController {

    @Autowired
    private FazendaService service;

    @PostMapping
    public Fazenda create(@Valid @RequestBody Fazenda fazenda) {
        return service.create(fazenda);
    }

    @GetMapping
    public List<Fazenda> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Fazenda findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Fazenda update(@PathVariable Long id,
                          @Valid @RequestBody Fazenda fazenda) {

        return service.update(id, fazenda);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

}