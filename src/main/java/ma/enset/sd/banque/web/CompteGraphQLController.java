package ma.enset.sd.banque.web;

import lombok.RequiredArgsConstructor;
import ma.enset.sd.banque.dto.CompteRequestDTO;
import ma.enset.sd.banque.dto.CompteResponseDTO;
import ma.enset.sd.banque.model.TypeCompte;
import ma.enset.sd.banque.service.ICompteService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

/**
 * API GraphQL du microservice (exposee sur /graphql, console sur /graphiql).
 */
@Controller
@RequiredArgsConstructor
public class CompteGraphQLController {

    private final ICompteService compteService;

    @QueryMapping
    public List<CompteResponseDTO> comptes() {
        return compteService.getAllComptes();
    }

    @QueryMapping
    public CompteResponseDTO compteById(@Argument Long id) {
        return compteService.getCompteById(id);
    }

    @QueryMapping
    public List<CompteResponseDTO> comptesByType(@Argument TypeCompte type) {
        return compteService.getComptesByType(type);
    }

    @MutationMapping
    public CompteResponseDTO addCompte(@Argument CompteRequestDTO input) {
        return compteService.addCompte(input);
    }

    @MutationMapping
    public CompteResponseDTO updateCompte(@Argument Long id, @Argument CompteRequestDTO input) {
        return compteService.updateCompte(id, input);
    }

    @MutationMapping
    public boolean deleteCompte(@Argument Long id) {
        compteService.deleteCompte(id);
        return true;
    }
}
