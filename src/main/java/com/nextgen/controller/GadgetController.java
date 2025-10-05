package com.nextgen.controller;

import com.nextgen.model.GadgetModel;
import com.nextgen.services.GadgetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/gadgets")
@RequiredArgsConstructor
@CrossOrigin("*")
public class GadgetController {
    private final GadgetService gadgetService;

    @GetMapping("/all")
    public ResponseEntity<List<GadgetModel>> getAll() {
        return ResponseEntity.ok(gadgetService.getAllGadgets());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GadgetModel> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(gadgetService.getGadgetById(id));
    }

    @PreAuthorize("hasAuthority('Admin')")
    @PostMapping("/create")
    public ResponseEntity<GadgetModel> create(@RequestBody GadgetModel model) {
        return ResponseEntity.ok(gadgetService.createGadget(model));
    }

    @PreAuthorize("hasAuthority('Admin')")
    @PutMapping("/{id}")
    public ResponseEntity<GadgetModel> update(@PathVariable Integer id, @RequestBody GadgetModel model) {
        return ResponseEntity.ok(gadgetService.updateGadget(id, model));
    }

    @PreAuthorize("hasAuthority('Admin')")
    @DeleteMapping("/{id}")
    public ResponseEntity<GadgetModel> delete(@PathVariable Integer id) {
        gadgetService.deleteGadget(id);
        return ResponseEntity.noContent().build();
    }
}
