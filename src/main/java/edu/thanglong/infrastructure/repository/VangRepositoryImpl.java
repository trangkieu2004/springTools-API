package edu.thanglong.infrastructure.repository;

import edu.thanglong.domain.model.Vang;
import edu.thanglong.domain.repository.VangRepository;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class VangRepositoryImpl implements VangRepository {

    private final Map<String, Vang> database = new HashMap<>();

    @Override
    public List<Vang> findAll() {
        return new ArrayList<>(database.values());
    }

    @Override
    public Vang findById(String maVang) {
        return database.get(maVang);
    }

    @Override
    public Vang save(Vang vang) {
        database.put(vang.getMaVang(), vang);
        return vang;
    }

    @Override
    public Vang update(String maVang, Vang vang) {
        database.put(maVang, vang);
        return vang;
    }

    @Override
    public boolean delete(String maVang) {
        return database.remove(maVang) != null;
    }
}
