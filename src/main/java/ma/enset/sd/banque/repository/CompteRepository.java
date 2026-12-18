package ma.enset.sd.banque.repository;

import ma.enset.sd.banque.model.Compte;
import ma.enset.sd.banque.model.TypeCompte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import java.util.List;

/**
 * Repository Spring Data JPA.
 * Expose egalement une API REST HAL via Spring Data REST sous /data-rest/comptes
 * avec la projection par defaut {@link CompteProjection}.
 */
@RepositoryRestResource(
        path = "comptes",
        collectionResourceRel = "comptes",
        itemResourceRel = "compte",
        excerptProjection = CompteProjection.class
)
public interface CompteRepository extends JpaRepository<Compte, Long> {

    @RestResource(path = "byType", rel = "byType")
    List<Compte> findByType(TypeCompte type);

    @RestResource(path = "bySoldeGreaterThan", rel = "bySoldeGreaterThan")
    List<Compte> findBySoldeGreaterThan(double solde);
}
