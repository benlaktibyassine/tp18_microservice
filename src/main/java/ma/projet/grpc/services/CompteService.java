package ma.projet.grpc.services;

import ma.projet.grpc.entities.Compte;
import ma.projet.grpc.repositories.CompteRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CompteService {
    private final CompteRepository repo;

    public CompteService(CompteRepository repo) {
        this.repo = repo;
    }

    public List<Compte> findAllComptes() {
        return repo.findAll();
    }

    public Compte findCompteById(String id) {
        return repo.findById(id).orElse(null);
    }

    public Compte saveCompte(Compte compte) {
        return repo.save(compte);
    }

    public void deleteCompte(String id) {
        repo.deleteById(id);
    }

    public long countComptes() {
        return repo.count();
    }
}