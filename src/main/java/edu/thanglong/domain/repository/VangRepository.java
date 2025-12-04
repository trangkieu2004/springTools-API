package edu.thanglong.domain.repository;

import edu.thanglong.domain.model.Vang;
import java.util.List;

public interface VangRepository {
    List<Vang> findAll();
    Vang findById(String maVang);
    Vang save(Vang vang);
    Vang update(String maVang, Vang vang);
    boolean delete(String maVang);
}
