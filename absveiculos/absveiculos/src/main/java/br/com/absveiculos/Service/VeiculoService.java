package br.com.absveiculos.Service;

import br.com.absveiculos.Model.Veiculo;
import br.com.absveiculos.Model.Veiculo.StatusVeiculo;
import br.com.absveiculos.Repository.VeiculoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;


@Service
public class VeiculoService {

    private final VeiculoRepository repository;

    // Injeção via construtor — mesma razão da Controller:
    // explícita, testável e sem magia do @Autowired no campo.
    public VeiculoService(VeiculoRepository repository) {
        this.repository = repository;
    }

    // LISTAR TODOS

    public List<Veiculo> listarTodos() {
        return repository.findAll();
    }

    // BUSCAR POR ID

    public Veiculo buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Veículo não encontrado com o ID: " + id));
    }


    // BUSCAR POR STATUS

    public List<Veiculo> buscarPorStatus(StatusVeiculo status) {
        return repository.findByStatus(status);
    }

    // CRIAR

    public Veiculo criar(Veiculo veiculo) {
        // Regra de negócio : todo veículo entra no estoque como DISPONIVEL
        veiculo.setStatus(StatusVeiculo.DISPONIVEL);

        // Registra a data de entrada automaticamente
        veiculo.setDataEntrada(LocalDate.now());

        // Regra de consistência: veículo novo não pode ter quilometragem
        if (veiculo.isNovo()) {
            veiculo.setQuilometragem(0);
        }

        return repository.save(veiculo);
    }

    // ATUALIZAR (PUT — substituição completa)

    public Veiculo atualizar(Long id, Veiculo dadosNovos) {
        // Garante que o recurso existe antes de tentar atualizar
        Veiculo existente = buscarPorId(id);

        // Atualizamos todos os campos editáveis
        existente.setMarca(dadosNovos.getMarca());
        existente.setModelo(dadosNovos.getModelo());
        existente.setVersao(dadosNovos.getVersao());
        existente.setAnoFabricacao(dadosNovos.getAnoFabricacao());
        existente.setAnoModelo(dadosNovos.getAnoModelo());
        existente.setCor(dadosNovos.getCor());
        existente.setCombustivel(dadosNovos.getCombustivel());
        existente.setCambio(dadosNovos.getCambio());
        existente.setQuilometragem(dadosNovos.getQuilometragem());
        existente.setPreco(dadosNovos.getPreco());
        existente.setPlaca(dadosNovos.getPlaca());
        existente.setChassi(dadosNovos.getChassi());
        existente.setNovo(dadosNovos.isNovo());


        return repository.save(existente);
    }

    // ATUALIZAR STATUS (PATCH parcial)

    public Veiculo atualizarStatus(Long id, StatusVeiculo novoStatus) {
        Veiculo veiculo = buscarPorId(id);

        // Regra de negócio: veículo VENDIDO não pode mudar de status
        if (veiculo.getStatus() == StatusVeiculo.VENDIDO) {
            throw new RuntimeException("Veículo já vendido não pode ter o status alterado.");
        }

        veiculo.setStatus(novoStatus);
        return repository.save(veiculo);
    }

    // DELETAR

    public void deletar(Long id) {
        // Garante que existe — lança exceção com mensagem clara se não
        buscarPorId(id);
        repository.deleteById(id);
    }
}