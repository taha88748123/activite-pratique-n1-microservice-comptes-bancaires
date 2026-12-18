package ma.enset.sd.banque.config;

import lombok.RequiredArgsConstructor;
import ma.enset.sd.banque.model.Compte;
import ma.enset.sd.banque.model.TypeCompte;
import ma.enset.sd.banque.repository.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

/**
 * Initialise quelques comptes de demonstration au demarrage.
 */
@Component
@RequiredArgsConstructor
@Profile("!test")
public class DataInitializer implements CommandLineRunner {

    private final CompteRepository compteRepository;

    @Override
    public void run(String... args) {
        if (compteRepository.count() == 0) {
            compteRepository.saveAll(List.of(
                    Compte.builder().solde(15000.0).dateCreation(LocalDate.of(2025, 1, 10)).type(TypeCompte.COURANT).build(),
                    Compte.builder().solde(52000.5).dateCreation(LocalDate.of(2024, 6, 22)).type(TypeCompte.EPARGNE).build(),
                    Compte.builder().solde(2300.0).dateCreation(LocalDate.of(2026, 3, 5)).type(TypeCompte.COURANT).build(),
                    Compte.builder().solde(78000.0).dateCreation(LocalDate.of(2023, 11, 30)).type(TypeCompte.EPARGNE).build()
            ));
        }
    }
}
