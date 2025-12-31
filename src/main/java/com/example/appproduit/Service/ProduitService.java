package com.example.appproduit.Service;

import com.example.appproduit.Model.Produit;
import com.example.appproduit.repo.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProduitService {

    @Autowired
    private ProduitRepository produitRepository;

    public List<Produit> getAllProduits(){
        return produitRepository.findAll();
    }
    public Optional<Produit> getProduitById(long id){
        return produitRepository.findById(id);
    }

    public Produit createproduit(Produit produit){
        return produitRepository.save(produit);
    }

    public Produit UpdateProduit(Long id, Produit ProduitDetails){
        return produitRepository.findById(id).map(produit -> {
            produit.setNom(ProduitDetails.getNom());
            produit.setPrix(ProduitDetails.getPrix());
            return produitRepository.save(produit);
        }).orElseThrow(() -> new RuntimeException("Produit Non Trouvez"));
    }

    public void deleteproduit(Long id){
        produitRepository.deleteById(id);
    }
}
