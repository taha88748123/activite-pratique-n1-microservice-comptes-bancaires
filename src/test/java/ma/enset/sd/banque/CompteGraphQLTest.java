package ma.enset.sd.banque;

import ma.enset.sd.banque.model.Compte;
import ma.enset.sd.banque.model.TypeCompte;
import ma.enset.sd.banque.repository.CompteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.graphql.tester.AutoConfigureGraphQlTester;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.graphql.test.tester.GraphQlTester;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@AutoConfigureGraphQlTester
@ActiveProfiles("test")
class CompteGraphQLTest {

    @Autowired
    private GraphQlTester graphQlTester;

    @Autowired
    private CompteRepository compteRepository;

    @BeforeEach
    void setUp() {
        compteRepository.deleteAll();
        compteRepository.save(Compte.builder().solde(1000).dateCreation(LocalDate.of(2025, 1, 1)).type(TypeCompte.COURANT).build());
        compteRepository.save(Compte.builder().solde(5000).dateCreation(LocalDate.of(2025, 2, 1)).type(TypeCompte.EPARGNE).build());
    }

    @Test
    void comptesQuery_shouldReturnAllComptes() {
        graphQlTester.document("""
                        query { comptes { id solde type dateCreation } }
                        """)
                .execute()
                .path("comptes")
                .entityList(Object.class)
                .hasSize(2);
    }

    @Test
    void comptesByTypeQuery_shouldFilterByType() {
        graphQlTester.document("""
                        query($type: TypeCompte!) { comptesByType(type: $type) { id solde type } }
                        """)
                .variable("type", "EPARGNE")
                .execute()
                .path("comptesByType")
                .entityList(Object.class)
                .hasSize(1);

        graphQlTester.document("""
                        query($type: TypeCompte!) { comptesByType(type: $type) { id solde type } }
                        """)
                .variable("type", "EPARGNE")
                .execute()
                .path("comptesByType[0].solde")
                .entity(Double.class)
                .isEqualTo(5000.0);
    }

    @Test
    void addCompteMutation_shouldCreateCompte() {
        Long createdId = graphQlTester.document("""
                        mutation { addCompte(input: {solde: 3300, type: COURANT}) { id solde type dateCreation } }
                        """)
                .execute()
                .path("addCompte.id")
                .entity(Long.class)
                .get();

        assertThat(createdId).isNotNull();
        assertThat(compteRepository.count()).isEqualTo(3);
    }

    @Test
    void updateAndDeleteCompteMutations_shouldWork() {
        Long id = compteRepository.findByType(TypeCompte.COURANT).get(0).getId();

        graphQlTester.document("""
                        mutation($id: ID!) { updateCompte(id: $id, input: {solde: 9999, type: EPARGNE}) { id solde type } }
                        """)
                .variable("id", id)
                .execute()
                .path("updateCompte.solde")
                .entity(Double.class)
                .isEqualTo(9999.0);

        graphQlTester.document("""
                        mutation($id: ID!) { deleteCompte(id: $id) }
                        """)
                .variable("id", id)
                .execute()
                .path("deleteCompte")
                .entity(Boolean.class)
                .isEqualTo(true);

        assertThat(compteRepository.existsById(id)).isFalse();
    }
}
