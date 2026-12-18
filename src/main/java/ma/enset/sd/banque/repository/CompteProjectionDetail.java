package ma.enset.sd.banque.repository;

import ma.enset.sd.banque.model.Compte;
import ma.enset.sd.banque.model.TypeCompte;
import org.springframework.data.rest.core.config.Projection;

import java.time.LocalDate;

/**
 * Projection Spring Data REST detaillee.
 * Utilisation : GET /data-rest/comptes?projection=p2
 */
@Projection(name = "p2", types = Compte.class)
public interface CompteProjectionDetail {
    Long getId();

    double getSolde();

    LocalDate getDateCreation();

    TypeCompte getType();
}
