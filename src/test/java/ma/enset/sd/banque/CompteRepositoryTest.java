package ma.enset.sd.banque;

import ma.enset.sd.banque.model.Compte;
import ma.enset.sd.banque.model.TypeCompte;
import ma.enset.sd.banque.repository.CompteRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test de la couche DAO (Spring Data JPA + H2).
 */
@DataJpaTest
class CompteRepositoryTest {

    @Autowired
    private CompteRepository compteRepository;

    @Test
    void shouldSaveAndFindByType() {
        compteRepository.save(Compte.builder().solde(500).dateCreation(LocalDate.now()).type(TypeCompte.COURANT).build());
        compteRepository.save(Compte.builder().solde(1500).dateCreation(LocalDate.now()).type(TypeCompte.EPARGNE).build());
        compteRepository.save(Compte.builder().solde(2500).dateCreation(LocalDate.now()).type(TypeCompte.COURANT).build());

        List<Compte> courants = compteRepository.findByType(TypeCompte.COURANT);
        List<Compte> epargnes = compteRepository.findByType(TypeCompte.EPARGNE);

        assertThat(compteRepository.count()).isEqualTo(3);
        assertThat(courants).hasSize(2);
        assertThat(epargnes).hasSize(1);
        assertThat(epargnes.get(0).getSolde()).isEqualTo(1500);
    }

    @Test
    void shouldFindBySoldeGreaterThan() {
        compteRepository.save(Compte.builder().solde(500).dateCreation(LocalDate.now()).type(TypeCompte.COURANT).build());
        compteRepository.save(Compte.builder().solde(5000).dateCreation(LocalDate.now()).type(TypeCompte.EPARGNE).build());

        List<Compte> riches = compteRepository.findBySoldeGreaterThan(1000);

        assertThat(riches).hasSize(1);
        assertThat(riches.get(0).getSolde()).isEqualTo(5000);
    }
}
