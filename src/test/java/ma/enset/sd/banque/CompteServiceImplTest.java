package ma.enset.sd.banque;

import ma.enset.sd.banque.dto.CompteRequestDTO;
import ma.enset.sd.banque.dto.CompteResponseDTO;
import ma.enset.sd.banque.exceptions.CompteNotFoundException;
import ma.enset.sd.banque.mapper.CompteMapper;
import ma.enset.sd.banque.model.Compte;
import ma.enset.sd.banque.model.TypeCompte;
import ma.enset.sd.banque.repository.CompteRepository;
import ma.enset.sd.banque.service.CompteServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CompteServiceImplTest {

    @Mock
    private CompteRepository compteRepository;

    @Spy
    private CompteMapper compteMapper = new CompteMapper();

    @InjectMocks
    private CompteServiceImpl compteService;

    @Test
    void addCompte_shouldSaveAndReturnDto() {
        CompteRequestDTO request = CompteRequestDTO.builder().solde(1000).type(TypeCompte.COURANT).build();
        when(compteRepository.save(any(Compte.class))).thenAnswer(inv -> {
            Compte c = inv.getArgument(0);
            c.setId(1L);
            return c;
        });

        CompteResponseDTO result = compteService.addCompte(request);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getSolde()).isEqualTo(1000);
        assertThat(result.getType()).isEqualTo(TypeCompte.COURANT);
        assertThat(result.getDateCreation()).isEqualTo(LocalDate.now().toString());
    }

    @Test
    void getAllComptes_shouldMapAllEntities() {
        when(compteRepository.findAll()).thenReturn(List.of(
                Compte.builder().id(1L).solde(100).dateCreation(LocalDate.of(2025, 1, 1)).type(TypeCompte.COURANT).build(),
                Compte.builder().id(2L).solde(200).dateCreation(LocalDate.of(2025, 2, 2)).type(TypeCompte.EPARGNE).build()
        ));

        List<CompteResponseDTO> result = compteService.getAllComptes();

        assertThat(result).hasSize(2);
        assertThat(result.get(0).getSolde()).isEqualTo(100);
        assertThat(result.get(1).getType()).isEqualTo(TypeCompte.EPARGNE);
    }

    @Test
    void getCompteById_whenMissing_shouldThrow() {
        when(compteRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> compteService.getCompteById(99L))
                .isInstanceOf(CompteNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    void updateCompte_shouldModifyExistingEntity() {
        Compte existing = Compte.builder().id(5L).solde(100).dateCreation(LocalDate.of(2025, 1, 1)).type(TypeCompte.COURANT).build();
        when(compteRepository.findById(5L)).thenReturn(Optional.of(existing));
        when(compteRepository.save(any(Compte.class))).thenAnswer(inv -> inv.getArgument(0));

        CompteResponseDTO result = compteService.updateCompte(5L,
                CompteRequestDTO.builder().solde(999.5).type(TypeCompte.EPARGNE).build());

        assertThat(result.getSolde()).isEqualTo(999.5);
        assertThat(result.getType()).isEqualTo(TypeCompte.EPARGNE);
    }

    @Test
    void deleteCompte_whenExists_shouldDelete() {
        when(compteRepository.existsById(3L)).thenReturn(true);

        compteService.deleteCompte(3L);

        verify(compteRepository).deleteById(3L);
    }

    @Test
    void deleteCompte_whenMissing_shouldThrow() {
        when(compteRepository.existsById(4L)).thenReturn(false);

        assertThatThrownBy(() -> compteService.deleteCompte(4L))
                .isInstanceOf(CompteNotFoundException.class);
    }
}
