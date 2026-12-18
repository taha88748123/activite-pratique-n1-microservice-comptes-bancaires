package ma.enset.sd.banque.service;

import ma.enset.sd.banque.dto.CompteRequestDTO;
import ma.enset.sd.banque.dto.CompteResponseDTO;
import ma.enset.sd.banque.model.TypeCompte;

import java.util.List;

/**
 * Contrat de la couche metier (service) de gestion des comptes.
 */
public interface ICompteService {

    List<CompteResponseDTO> getAllComptes();

    CompteResponseDTO getCompteById(Long id);

    List<CompteResponseDTO> getComptesByType(TypeCompte type);

    CompteResponseDTO addCompte(CompteRequestDTO request);

    CompteResponseDTO updateCompte(Long id, CompteRequestDTO request);

    void deleteCompte(Long id);
}
