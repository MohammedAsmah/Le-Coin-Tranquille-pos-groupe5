package com.example.pos.repository;

import com.example.pos.entity.Commande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CommandeRepository extends JpaRepository<Commande, Long> {

    // Méthode personnalisée : trouver les commandes entre deux dates
    List<Commande> findByDateBetween(LocalDateTime debut, LocalDateTime fin);

    // Méthode personnalisée : trouver les commandes triées par date (les plus récentes en premier)
    List<Commande> findAllByOrderByDateDesc();
}