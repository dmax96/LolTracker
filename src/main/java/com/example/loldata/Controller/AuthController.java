package com.example.loldata.Controller;


import com.example.loldata.DTO.UserDTO;
import com.example.loldata.ENUM.ERole;
import com.example.loldata.Model.Role;
import com.example.loldata.Model.User;
import com.example.loldata.Repository.RoleRepository;
import com.example.loldata.Repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.HashSet;
import java.util.Set;

@Controller
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    UserRepository userRepository;

    @Autowired
    RoleRepository roleRepository;

    @Autowired
    PasswordEncoder encoder;

    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@Valid @RequestBody UserDTO userDTO) {
        // 1. Controlla se lo username esiste già
        if (userRepository.existsByUsername(userDTO.getUsername())) {
            return ResponseEntity.badRequest().body("Errore: Username già in uso!");
        }

        // 2. Crea il nuovo utente
        User user = new User();
        user.setUsername(userDTO.getUsername());
        user.setEmail(userDTO.getEmail());

        // QUI SUCCEDE LA MAGIA: Criptiamo la password
        user.setPassword(encoder.encode(userDTO.getPassword()));

        // 3. Assegna i ruoli (Default: ROLE_USER)
        Set<Role> roles = new HashSet<>();
        Role userRole = roleRepository.findByName(ERole.ROLE_USER)
                .orElseThrow(() -> new RuntimeException("Errore: Ruolo non trovato."));
        roles.add(userRole);
        user.setRoles(roles);

        // 4. Salva su Postgres
        userRepository.save(user);

        return ResponseEntity.ok("Utente registrato con successo!");
    }

}
