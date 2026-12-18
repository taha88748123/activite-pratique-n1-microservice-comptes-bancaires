package ma.enset.sd.banque.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.sd.banque.model.TypeCompte;

/**
 * DTO de sortie representant un compte bancaire.
 * La date est exposee au format ISO (yyyy-MM-dd) pour etre compatible REST et GraphQL.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompteResponseDTO {
    private Long id;
    private double solde;
    private String dateCreation;
    private TypeCompte type;
}
