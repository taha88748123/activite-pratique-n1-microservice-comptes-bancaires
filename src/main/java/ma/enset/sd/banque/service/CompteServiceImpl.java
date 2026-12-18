package ma.enset.sd.banque.service;

import lombok.RequiredArgsConstructor;
import ma.enset.sd.banque.dto.CompteRequestDTO;
import ma.enset.sd.banque.dto.CompteResponseDTO;
import ma.enset.sd.banque.exceptions.CompteNotFoundException;
import ma.enset.sd.banque.mapper.CompteMapper;
import ma.enset.sd.banque.model.Compte;
import ma.enset.sd.banque.model.TypeCompte;
import ma.enset.sd.banque.repository.CompteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class CompteServiceImpl implements ICompteService {

    private final CompteRepository compteRepository;
    private final CompteMapper compteMapper;

    @Override
    @Transactional(readOnly = true)
    public List<CompteResponseDTO> getAllComptes() {
        return compteRepository.findAll()
                .stream()
                .map(compteMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CompteResponseDTO getCompteById(Long id) {
        Compte compte = compteRepository.findById(id)
                .orElseThrow(() -> new CompteNotFoundException(id));
        return compteMapper.toResponseDTO(compte);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompteResponseDTO> getComptesByType(TypeCompte type) {
        return compteRepository.findByType(type)
                .stream()
                .map(compteMapper::toResponseDTO)
                .toList();
    }

    @Override
    public CompteResponseDTO addCompte(CompteRequestDTO request) {
        Compte compte = compteMapper.toEntity(request);
        Compte saved = compteRepository.save(compte);
        return compteMapper.toResponseDTO(saved);
    }

    @Override
    public CompteResponseDTO updateCompte(Long id, CompteRequestDTO request) {
        Compte compte = compteRepository.findById(id)
                .orElseThrow(() -> new CompteNotFoundException(id));
        compteMapper.updateEntity(request, compte);
        Compte saved = compteRepository.save(compte);
        return compteMapper.toResponseDTO(saved);
    }

    @Override
    public void deleteCompte(Long id) {
        if (!compteRepository.existsById(id)) {
            throw new CompteNotFoundException(id);
        }
        compteRepository.deleteById(id);
    }
}
