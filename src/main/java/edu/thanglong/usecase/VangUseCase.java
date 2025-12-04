package edu.thanglong.usecase;

import edu.thanglong.domain.model.Vang;
import edu.thanglong.domain.repository.VangRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VangUseCase {

    private final VangRepository vangRepository;

    public VangUseCase(VangRepository vangRepository) {
        this.vangRepository = vangRepository;
    }

    public List<Vang> getAll() {
        return vangRepository.findAll();
    }

    public Vang getById(String maVang) {
        return vangRepository.findById(maVang);
    }

    public Vang create(Vang vang) {
        return vangRepository.save(vang);
    }

    public Vang update(String maVang, Vang vang) {
        return vangRepository.update(maVang, vang);
    }

    public boolean delete(String maVang) {
        return vangRepository.delete(maVang);
    }
}
