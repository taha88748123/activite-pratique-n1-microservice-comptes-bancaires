package ma.enset.sd.banque.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.sd.banque.model.TypeCompte;

/**
 * DTO d'entree pour la creation / mise a jour d'un compte.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompteRequestDTO {

    @PositiveOrZero(message = "Le solde doit etre positif ou nul")
    private double solde;

    @NotNull(message = "Le type de compte est obligatoire")
    private TypeCompte type;
}
