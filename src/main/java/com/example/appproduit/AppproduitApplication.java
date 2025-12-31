package com.example.appproduit;

import com.example.appproduit.Model.Produit;
import com.example.appproduit.repo.ProduitRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AppproduitApplication {

    public static void main(String[] args) {
        SpringApplication.run(AppproduitApplication.class, args);
    }
    @Bean
    CommandLineRunner initDatabase(ProduitRepository repository) {
        return args -> {
            System.out.println("🔄 Initialisation de la base de données...");

            repository.save(new Produit(1L, "Laptop HP", 999.99));
            repository.save(new Produit(2L, "Souris Logitech", 29.99));
            repository.save(new Produit(3L, "Clavier Mécanique", 89.99));
            repository.save(new Produit(4L, "Écran Dell 27\"", 349.99));
            repository.save(new Produit(5L, "Webcam HD", 59.99));
            repository.save(new Produit(6L, "Casque Audio", 79.99));
            repository.save(new Produit(7L, "Imprimante Laser", 199.99));
            repository.save(new Produit(8L, "Disque SSD 1TB", 119.99));

            System.out.println("✅ " + repository.count() + " produits insérés avec succès !");
        };
    }


}
