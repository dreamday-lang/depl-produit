package com.example.appproduit.Controller;

import com.example.appproduit.Model.Produit;
import com.example.appproduit.Service.ProduitService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/produits")
@Tag(name = "Gestion des Produits", description = "API pour gérer les produits")
public class ProduitController {

    @Autowired
    private ProduitService produitService;

    @Operation(summary = "Obtenir tous les produits", description = "Récupère la liste complète des produits")
    @GetMapping
    public List<Produit> getAllProduit() {
        return produitService.getAllProduits();
    }

    @Operation(summary = "Obtenir un produit par ID", description = "Récupère un produit spécifique par son identifiant")
    @GetMapping("/{id}")
    public ResponseEntity<Produit> getProduitById(
            @Parameter(description = "ID du produit", required = true) @PathVariable Long id) {
        return produitService.getProduitById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Ajouter un produit", description = "Crée un nouveau produit")
    @PostMapping
    public Produit createProduit(
            @Parameter(description = "Produit à ajouter", required = true) @RequestBody Produit produit) {
        return produitService.createproduit(produit);
    }

    @Operation(summary = "Modifier un produit", description = "Met à jour un produit existant")
    @PutMapping("/{id}")
    public Produit updateProduitById(
            @Parameter(description = "ID du produit", required = true) @PathVariable Long id,
            @Parameter(description = "Produit à mettre à jour", required = true) @RequestBody Produit produit) {
        return produitService.UpdateProduit(id, produit);
    }

    @Operation(summary = "Supprimer un produit", description = "Supprime un produit par son ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletproduit(
            @Parameter(description = "ID du produit", required = true) @PathVariable Long id) {
        produitService.deleteproduit(id);
        return ResponseEntity.noContent().build();
    }


}