package com.nextgen.controller;

import com.nextgen.model.ChangePasswordRequest;
import com.nextgen.model.KorisnikModel;
import com.nextgen.services.KorisnikService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/korisnik")
@RequiredArgsConstructor
@CrossOrigin("*")
public class KorisnikController {

    private final KorisnikService korisnikService;

    @GetMapping("/me")
    public ResponseEntity<KorisnikModel> getMyProfile(@RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(korisnikService.getMyProfile(token));
    }

    @PutMapping("/change-password")
    public ResponseEntity<Void> changePassword(
            @RequestHeader("Authorization") String token,
            @RequestBody ChangePasswordRequest request
            ) {
        korisnikService.changePassword(token, request);
        return ResponseEntity.ok().build();
    }
}
