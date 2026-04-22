package btvn.it210_ss13_ex5.service;

import btvn.it210_ss13_ex5.repository.PrescriptionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class PrescriptionService {
    private final PrescriptionRepository repository;

    public PrescriptionService(PrescriptionRepository repository) {
        this.repository = repository;
    }

    public List<Prescription> getAll() { return repository.findAll(); }
    public List<Prescription> search(String code) { return repository.findByPatientCode(code); }
    public void save(Prescription p) { repository.save(p); }
    public Prescription getWithDetails(Long id) { return repository.findByIdWithDetails(id); }
}
