package com.example.loldata.component;

import com.example.loldata.ENUM.ERole;
import com.example.loldata.Model.Role;
import com.example.loldata.Repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;



//Component che serve per caricare i Ruoli nel database al suo primo avvio.


@Component
public class SetupDataLoader implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public void run(String... args) throws Exception {
        // Se la tabella dei ruoli è vuota, inseriamo i valori di default
        if (roleRepository.count() == 0) {
            Role userRole = new Role();
            userRole.setName(ERole.ROLE_USER);
            roleRepository.save(userRole);

            Role adminRole = new Role();
            adminRole.setName(ERole.ROLE_ADMIN);
            roleRepository.save(adminRole);

            System.out.println("Ruoli inizializzati nel database Postgres!");
        }
    }
}