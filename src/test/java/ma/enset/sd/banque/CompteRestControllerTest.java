package ma.enset.sd.banque;

import ma.enset.sd.banque.dto.CompteRequestDTO;
import ma.enset.sd.banque.dto.CompteResponseDTO;
import ma.enset.sd.banque.exceptions.CompteNotFoundException;
import ma.enset.sd.banque.model.TypeCompte;
import ma.enset.sd.banque.service.ICompteService;
import ma.enset.sd.banque.web.CompteRestController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = CompteRestController.class)
class CompteRestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ICompteService compteService;

    @Test
    void getAllComptes_shouldReturnList() throws Exception {
        when(compteService.getAllComptes()).thenReturn(List.of(
                CompteResponseDTO.builder().id(1L).solde(1000).dateCreation("2025-01-01").type(TypeCompte.COURANT).build(),
                CompteResponseDTO.builder().id(2L).solde(2000).dateCreation("2025-02-01").type(TypeCompte.EPARGNE).build()
        ));

        mockMvc.perform(get("/api/comptes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].type").value("COURANT"))
                .andExpect(jsonPath("$[1].solde").value(2000));
    }

    @Test
    void getCompte_shouldReturnCompte() throws Exception {
        when(compteService.getCompteById(1L)).thenReturn(
                CompteResponseDTO.builder().id(1L).solde(1000).dateCreation("2025-01-01").type(TypeCompte.COURANT).build());

        mockMvc.perform(get("/api/comptes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.solde").value(1000));
    }

    @Test
    void getCompte_whenMissing_shouldReturn404() throws Exception {
        when(compteService.getCompteById(99L)).thenThrow(new CompteNotFoundException(99L));

        mockMvc.perform(get("/api/comptes/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.detail").value("Compte introuvable : 99"));
    }

    @Test
    void addCompte_shouldReturn201() throws Exception {
        when(compteService.addCompte(any(CompteRequestDTO.class))).thenReturn(
                CompteResponseDTO.builder().id(10L).solde(2500).dateCreation("2026-12-17").type(TypeCompte.EPARGNE).build());

        mockMvc.perform(post("/api/comptes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"solde\":2500,\"type\":\"EPARGNE\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(10))
                .andExpect(jsonPath("$.type").value("EPARGNE"));
    }

    @Test
    void addCompte_withInvalidBody_shouldReturn400() throws Exception {
        mockMvc.perform(post("/api/comptes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"solde\":2500}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("Erreur de validation"));
    }

    @Test
    void updateCompte_shouldReturnUpdatedCompte() throws Exception {
        when(compteService.updateCompte(eq(1L), any(CompteRequestDTO.class))).thenReturn(
                CompteResponseDTO.builder().id(1L).solde(777).dateCreation("2025-01-01").type(TypeCompte.COURANT).build());

        mockMvc.perform(put("/api/comptes/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"solde\":777,\"type\":\"COURANT\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.solde").value(777));
    }

    @Test
    void deleteCompte_shouldReturn204() throws Exception {
        mockMvc.perform(delete("/api/comptes/1"))
                .andExpect(status().isNoContent());
    }
}
