package ma.enset.sd.banque.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.enset.sd.banque.dto.CompteRequestDTO;
import ma.enset.sd.banque.dto.CompteResponseDTO;
import ma.enset.sd.banque.model.TypeCompte;
import ma.enset.sd.banque.service.ICompteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/comptes")
@RequiredArgsConstructor
@Tag(name = "Comptes Bancaires", description = "API REST de gestion des comptes bancaires")
public class CompteRestController {

    private final ICompteService compteService;

    @GetMapping
    @Operation(summary = "Lister tous les comptes")
    public List<CompteResponseDTO> getAllComptes() {
        return compteService.getAllComptes();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un compte par son identifiant")
    public ResponseEntity<CompteResponseDTO> getCompte(@PathVariable Long id) {
        return ResponseEntity.ok(compteService.getCompteById(id));
    }

    @GetMapping("/search")
    @Operation(summary = "Rechercher les comptes par type (COURANT ou EPARGNE)")
    public List<CompteResponseDTO> getComptesByType(@RequestParam TypeCompte type) {
        return compteService.getComptesByType(type);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Creer un nouveau compte bancaire")
    public CompteResponseDTO addCompte(@Valid @RequestBody CompteRequestDTO request) {
        return compteService.addCompte(request);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre a jour un compte bancaire")
    public CompteResponseDTO updateCompte(@PathVariable Long id, @Valid @RequestBody CompteRequestDTO request) {
        return compteService.updateCompte(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un compte bancaire")
    public void deleteCompte(@PathVariable Long id) {
        compteService.deleteCompte(id);
    }
}
