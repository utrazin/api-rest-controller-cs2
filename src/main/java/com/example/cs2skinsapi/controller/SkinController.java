package com.example.cs2skinsapi.controller;

import com.example.cs2skinsapi.model.Skin;
import com.example.cs2skinsapi.service.SkinService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/skins")
public class SkinController {

    private final SkinService skinService;

    public SkinController(SkinService skinService) {
        this.skinService = skinService;
    }

    // POST – cria nova skin
    @PostMapping
    public ResponseEntity<Skin> createSkin(@RequestBody Skin skin) {
        Skin created = skinService.create(skin);
        URI location = URI.create("/skins/" + created.getId());
        return ResponseEntity.created(location).body(created);
    }

    // GET – todos
    @GetMapping
    public List<Skin> getAllSkins() {
        return skinService.findAll();
    }

    // GET – por ID
    @GetMapping("/{id}")
    public ResponseEntity<Skin> getSkinById(@PathVariable Long id) {
        return skinService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET – filtro/consulta (example: raridade)
    @GetMapping("/search")
    public List<Skin> searchByRaridade(@RequestParam String raridade) {
        return skinService.findByRaridade(raridade);
    }

    // DELETE – apaga por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSkin(@PathVariable Long id) {
        boolean removed = skinService.deleteById(id);
        if (removed) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}