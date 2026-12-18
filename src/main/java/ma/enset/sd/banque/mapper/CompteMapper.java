package ma.enset.sd.banque.mapper;

import ma.enset.sd.banque.dto.CompteRequestDTO;
import ma.enset.sd.banque.dto.CompteResponseDTO;
import ma.enset.sd.banque.model.Compte;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

/**
 * Mapper manuel entre l'entite JPA {@link Compte} et les DTOs.
 * (Equivalent d'un mapper MapStruct, sans generation de code.)
 */
@Component
public class CompteMapper {

    public Compte toEntity(CompteRequestDTO dto) {
        return Compte.builder()
                .solde(dto.getSolde())
                .type(dto.getType())
                .dateCreation(LocalDate.now())
                .build();
    }

    public void updateEntity(CompteRequestDTO dto, Compte cible) {
        cible.setSolde(dto.getSolde());
        cible.setType(dto.getType());
    }

    public CompteResponseDTO toResponseDTO(Compte compte) {
        return CompteResponseDTO.builder()
                .id(compte.getId())
                .solde(compte.getSolde())
                .dateCreation(compte.getDateCreation() != null ? compte.getDateCreation().toString() : null)
                .type(compte.getType())
                .build();
    }
}
