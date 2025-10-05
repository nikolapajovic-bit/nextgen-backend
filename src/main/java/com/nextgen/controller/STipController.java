package com.nextgen.controller;

import com.nextgen.model.SProizvodjacModel;
import com.nextgen.model.STipModel;
import com.nextgen.services.SProizvodjacService;
import com.nextgen.services.STipService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/s_tip")
@RequiredArgsConstructor
@CrossOrigin("*")
public class STipController {
    private final STipService tipService;

    @GetMapping("/all")
    public ResponseEntity<List<STipModel>> getAll() {
        return ResponseEntity.ok(tipService.getAll());
    }
}
