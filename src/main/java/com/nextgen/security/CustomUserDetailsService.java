package com.nextgen.security;

import com.nextgen.entities.Korisnik;
import com.nextgen.repositories.IKorisnikRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final IKorisnikRepository korisnikRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Korisnik korisnik = korisnikRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Korisnik nije pronađen"));

        return new User(
                korisnik.getUsername(),
                korisnik.getPassword(),
                List.of(new SimpleGrantedAuthority(korisnik.getUloga().getUloga()))
        );
    }
}
