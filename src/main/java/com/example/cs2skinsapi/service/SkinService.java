package com.example.cs2skinsapi.service;

import com.example.cs2skinsapi.model.Skin;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class SkinService {
    private final List<Skin> skins = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong();

    public SkinService() {
        inicializarSkins();
    }

    private void inicializarSkins() {
        adicionar("AK-47 | Redline", "Classified", 150.00);
        adicionar("AWP | Asiimov", "Covert", 400.00);
        adicionar("M4A1-S | Golden Coil", "Covert", 350.00);
        adicionar("USP-S | Kill Confirmed", "Covert", 280.00);
        adicionar("Glock-18 | Water Elemental", "Restricted", 45.00);
        adicionar("Desert Eagle | Blaze", "Covert", 600.00);
        adicionar("AK-47 | Neon Rider", "Classified", 180.00);
        adicionar("AWP | Dragon Lore", "Contraband", 7000.00);
        adicionar("P90 | Death by Kitty", "Classified", 90.00);
        adicionar("FAMAS | Mecha Industries", "Restricted", 60.00);
        adicionar("MP9 | Starlight Protector", "Classified", 120.00);
        adicionar("MAC-10 | Disco Tech", "Restricted", 50.00);
        adicionar("M4A4 | Howl", "Contraband", 6500.00);
        adicionar("AK-47 | Frontside Misty", "Classified", 70.00);
        adicionar("AWP | Wildfire", "Covert", 300.00);
        adicionar("Five-SeveN | Monkey Business", "Restricted", 40.00);
        adicionar("UMP-45 | Primal Saber", "Classified", 55.00);
        adicionar("P250 | See Ya Later", "Restricted", 35.00);
        adicionar("CZ75-Auto | Victoria", "Classified", 80.00);
        adicionar("M4A1-S | Hyper Beast", "Covert", 250.00);
    }

    private void adicionar(String nome, String raridade, double preco) {
        Skin skin = new Skin(counter.incrementAndGet(), nome, raridade, preco);
        skins.add(skin);
    }

    public Skin create(Skin skin) {
        skin.setId(counter.incrementAndGet());
        skins.add(skin);
        return skin;
    }

    public List<Skin> findAll() {
        return skins;
    }

    public Optional<Skin> findById(Long id) {
        return skins.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst();
    }

    public List<Skin> findByRaridade(String raridade) {
        return skins.stream()
                .filter(s -> s.getRaridade().equalsIgnoreCase(raridade))
                .collect(Collectors.toList());
    }

    public boolean deleteById(Long id) {
        return skins.removeIf(s -> s.getId().equals(id));
    }
}