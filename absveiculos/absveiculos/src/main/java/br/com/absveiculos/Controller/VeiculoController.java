package br.com.absveiculos.Controller;

import br.com.absveiculos.Model.Veiculo;
import br.com.absveiculos.Model.Veiculo.StatusVeiculo;
import br.com.absveiculos.Service.VeiculoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/veiculos")
// @CrossOrigin removido — CORS agora é gerenciado globalmente pela CorsConfig
public class VeiculoController {

    private final VeiculoService service;

    public VeiculoController(VeiculoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Veiculo>> listarTodos() {
        List<Veiculo> veiculos = service.listarTodos();
        return ResponseEntity.ok(veiculos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Veiculo> buscarPorId(@PathVariable Long id) {
        Veiculo veiculo = service.buscarPorId(id);
        return ResponseEntity.ok(veiculo);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Veiculo>> buscarPorStatus(@PathVariable StatusVeiculo status) {
        List<Veiculo> veiculos = service.buscarPorStatus(status);
        return ResponseEntity.ok(veiculos);
    }

    @PostMapping
    public ResponseEntity<Veiculo> criar(@RequestBody Veiculo veiculo) {
        Veiculo criado = service.criar(veiculo);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Veiculo> atualizar(@PathVariable Long id, @RequestBody Veiculo veiculo) {
        Veiculo atualizado = service.atualizar(id, veiculo);
        return ResponseEntity.ok(atualizado);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Veiculo> atualizarStatus(
            @PathVariable Long id,
            @RequestParam StatusVeiculo status) {
        Veiculo atualizado = service.atualizarStatus(id, status);
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}