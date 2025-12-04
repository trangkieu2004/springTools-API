package edu.thanglong.presentation;

import edu.thanglong.domain.model.Vang;
import edu.thanglong.usecase.VangUseCase;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vang")
@CrossOrigin(origins = "*")
public class VangController {

    private final VangUseCase vangUseCase;

    public VangController(VangUseCase vangUseCase) {
        this.vangUseCase = vangUseCase;
    }

    @GetMapping
    public List<Vang> getAll() {
        return vangUseCase.getAll();
    }

    @GetMapping("/{id}")
    public Vang getById(@PathVariable("id") String id) {
        return vangUseCase.getById(id);
    }

    @PostMapping
    public Vang create(@RequestBody Vang vang) {
        return vangUseCase.create(vang);
    }

    @PutMapping("/{id}")
    public Vang update(@PathVariable("id") String id, @RequestBody Vang vang) {
        return vangUseCase.update(id, vang);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable("id") String id) {
        return vangUseCase.delete(id);
    }
}
