// src/main/java/org/tp/springdatarest/SpringDataRest.java
package org.tp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import org.springframework.boot.*;
import org.tp.modele.*;



import org.tp.modele.ProprietaireRepo;
import org.tp.modele.VoitureRepo;
import org.tp.modele.Proprietaire;
import org.tp.modele.Voiture;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringDataRest {


    @Autowired
        private VoitureRepo voitureRepo;
        @Autowired private ProprietaireRepo proprietaireRepo;

        public static void main(String[] args) {
            SpringApplication.run(SpringDataRest.class, args);
        }

        @Bean
        CommandLineRunner runner() {
            return args -> {
                var p1 = new Proprietaire("Ali", "Hassan");
                var p2 = new Proprietaire("Najat", "Bani");
                proprietaireRepo.save(p1);
                proprietaireRepo.save(p2);

                // tu peux lier une voiture au proprio si tu veux
                var v1 = new Voiture("Toyota","Corolla","Grise","A-1-9090",2018,95000);
                v1.setProprietaire(p1);
                voitureRepo.save(v1);

                voitureRepo.save(new Voiture("Ford","Fiesta","Rouge","A-2-8090",2015,90000));
                voitureRepo.save(new Voiture("Honda","CRV","Bleu","A-3-7090",2016,140000));
            };
        }

    }