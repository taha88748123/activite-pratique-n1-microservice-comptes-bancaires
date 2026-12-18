package ma.enset.sd.banque.repository;

import ma.enset.sd.banque.model.TypeCompte;
import org.springframework.data.rest.core.config.Projection;

/**
 * Projection Spring Data REST (excerpt) : expose uniquement id, solde et type.
 * Utilisation : GET /data-rest/comptes?projection=p1
 */
@Projection(name = "p1", types = ma.enset.sd.banque.model.Compte.class)
public interface CompteProjection {
    Long getId();

    double getSolde();

    TypeCompte getType();
}
