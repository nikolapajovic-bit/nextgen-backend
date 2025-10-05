package com.nextgen.controller;

import com.nextgen.model.KorisnikModel;
import com.nextgen.services.KorisnikService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {
    private final KorisnikService korisnikService;

    @GetMapping("/korisnici")
    public ResponseEntity<List<KorisnikModel>> getAllKorisnici() {
        return ResponseEntity.ok(korisnikService.getAllKorisnici());
    }

    @PutMapping("/promote/{id}")
    public ResponseEntity<KorisnikModel> promoteToAdmin(@PathVariable Integer id) {
        return ResponseEntity.ok(korisnikService.promoteToAdmin(id));
    }
}
