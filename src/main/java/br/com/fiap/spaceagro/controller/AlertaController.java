package br.com.fiap.spaceagro.controller;

import br.com.fiap.spaceagro.entity.Alerta;
import br.com.fiap.spaceagro.service.AlertaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alertas")
public class AlertaController {

    @Autowired
    private AlertaService service;

    @PostMapping
    public Alerta create(@Valid @RequestBody Alerta alerta) {
        return service.create(alerta);
    }

    @GetMapping
    public List<Alerta> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Alerta findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Alerta update(@PathVariable Long id,
                         @Valid @RequestBody Alerta alerta) {

        return service.update(id, alerta);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}