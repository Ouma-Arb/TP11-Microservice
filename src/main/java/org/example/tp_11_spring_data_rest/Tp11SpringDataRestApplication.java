package org.example.tp_11_spring_data_rest;

import org.example.tp_11_spring_data_rest.entities.Client;
import org.example.tp_11_spring_data_rest.entities.Compte;
import org.example.tp_11_spring_data_rest.entities.TypeCompte;
import org.example.tp_11_spring_data_rest.repositories.ClientRepository;
import org.example.tp_11_spring_data_rest.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import java.util.Date;

@SpringBootApplication
public class Tp11SpringDataRestApplication {

    public static void main(String[] args) {
        SpringApplication.run(Tp11SpringDataRestApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CompteRepository compteRepository, ClientRepository clientRepository, RepositoryRestConfiguration restConfiguration) {
        return args -> {
            // Exposition des IDs dans les réponses JSON
            restConfiguration.exposeIdsFor(Compte.class, Client.class);

            // Création des clients
            Client c1 = clientRepository.save(new Client(null, "Amal", "amal@example.com", null));
            Client c2 = clientRepository.save(new Client(null, "Ali", "ali@example.com", null));

            // Création des comptes associés aux clients
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE, c1));
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.COURANT, c1));
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE, c2));

            // Affichage des comptes créés dans la console
            compteRepository.findAll().forEach(c -> {
                System.out.println(c.toString());
            });
        };
    }
}
