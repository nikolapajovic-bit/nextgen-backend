package com.nextgen.services;

import com.nextgen.entities.Korisnik;
import com.nextgen.entities.Uloga;
import com.nextgen.model.AuthRequest;
import com.nextgen.model.AuthResponse;
import com.nextgen.model.RegisterRequest;
import com.nextgen.repositories.IKorisnikRepository;
import com.nextgen.repositories.IUlogaRepository;
import com.nextgen.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final IKorisnikRepository korisnikRepository;
    private final IUlogaRepository ulogaRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    public void register(RegisterRequest request) {
        Uloga userRole = ulogaRepository.findById(2).orElseThrow();

        Korisnik korisnik = Korisnik.builder()
                .ime(request.getIme())
                .prezime(request.getPrezime())
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .uloga(userRole)
                .build();

        korisnikRepository.save(korisnik);
    }

    public AuthResponse login(AuthRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        Korisnik korisnik = korisnikRepository.findByUsername(request.getUsername()).orElseThrow();
        String token = jwtUtil.generateToken(korisnik);

        return AuthResponse.builder()
                .token(token)
                .role(korisnik.getUloga().getUloga())
                .build();
    }
}
