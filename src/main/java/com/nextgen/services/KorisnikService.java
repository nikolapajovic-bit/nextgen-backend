package com.nextgen.services;

import com.nextgen.entities.Korisnik;
import com.nextgen.entities.Uloga;
import com.nextgen.mappers.KorisnikMapper;
import com.nextgen.model.ChangePasswordRequest;
import com.nextgen.model.KorisnikModel;
import com.nextgen.repositories.IKorisnikRepository;
import com.nextgen.repositories.IUlogaRepository;
import com.nextgen.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class KorisnikService {

    private final IKorisnikRepository korisnikRepository;
    private final IUlogaRepository ulogaRepository;
    private final KorisnikMapper korisnikMapper;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public List<KorisnikModel> getAllKorisnici() {
        return korisnikRepository.findAll()
                .stream()
                .map(korisnikMapper::toModel)
                .collect(Collectors.toList());
    }

    public KorisnikModel promoteToAdmin(Integer id) {
        Korisnik korisnik = korisnikRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Korisnik nije pronađen"));

        Uloga adminUloga = ulogaRepository.findByUloga("Admin")
                .orElseThrow(() -> new RuntimeException("Uloga Admin nije pronađena"));

        korisnik.setUloga(adminUloga);
        korisnikRepository.save(korisnik);
        return korisnikMapper.toModel(korisnik);
    }

    public KorisnikModel getMyProfile(String token) {
        String username = jwtUtil.extractUsername(token.replace("Bearer ", ""));
        Korisnik korisnik = korisnikRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Korisnik nije pronađen"));
        return korisnikMapper.toModel(korisnik);
    }

    public void changePassword(String token, ChangePasswordRequest request) {
        String username = jwtUtil.extractUsername(token.replace("Bearer ", ""));
        Korisnik korisnik = korisnikRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Korisnik nije pronadjen"));

        if(!passwordEncoder.matches(request.getOldPassword(), korisnik.getPassword())) {
            throw new RuntimeException("Stara lozinka nije tacna");
        }

        korisnik.setPassword(passwordEncoder.encode(request.getNewPassword()));
        korisnikRepository.save(korisnik);
    }
}
