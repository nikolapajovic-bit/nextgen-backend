package com.nextgen.controller;

import com.nextgen.model.SProizvodjacModel;
import com.nextgen.services.SProizvodjacService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/s_proizvodjac")
@RequiredArgsConstructor
@CrossOrigin("*")
public class SProizvodjacController {
    private final SProizvodjacService proizvodjacService;

    @GetMapping("/all")
    public ResponseEntity<List<SProizvodjacModel>> getAll() {
        return ResponseEntity.ok(proizvodjacService.getAll());
    }
}
