package com.mundiabook.mundibook;

import com.mundiabook.mundibook.entities.Auteur;
import com.mundiabook.mundibook.entities.Livre;
import com.mundiabook.mundibook.repositories.AuteurRepo;
import com.mundiabook.mundibook.repositories.LivreRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class MundiBookApplication {

    public static void main(String[] args) {
        SpringApplication.run(MundiBookApplication.class, args);
    }
    @Bean
    CommandLineRunner commandLineRunner(AuteurRepo auteurRepo, LivreRepo livreRepo) {
        return args -> {
            Auteur auteur = Auteur.builder()
                    .nom("Hugo")
                    .pays("France")
                    .build();
            Livre livre1 = Livre.builder()
                    .titre("Les Mesirables")
                    .auteur(auteur)
                    .build();
            auteur.getLivres().add(livre1);
            Livre livre2 = Livre.builder()
                    .titre("Notre dame de paris")
                    .auteur(auteur)
                    .build();
            auteur.getLivres().add(livre2);

            auteurRepo.save(auteur);
            //-----------------------Auteur avec ses livres-----------------
            Auteur aut = auteurRepo.findById(1L).get();
            System.out.println("-------------info auteur----------");
            System.out.println(aut.getNom());
            System.out.println(aut.getLivres().size());

            for(Livre livre : aut.getLivres()) {
                System.out.println("Titre: " + livre.getTitre());
            }




        };
    }
}
