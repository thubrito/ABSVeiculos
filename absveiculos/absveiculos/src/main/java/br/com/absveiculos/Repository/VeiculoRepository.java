package br.com.absveiculos.Repository;

import br.com.absveiculos.Model.Veiculo;
import br.com.absveiculos.Model.Veiculo.StatusVeiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {

    List<Veiculo> findByStatus(StatusVeiculo status);

    List<Veiculo> findByMarca(String marca);

    List<Veiculo> findByMarcaAndModelo(String marca, String modelo);

    List<Veiculo> findByPrecoBetween(BigDecimal precoMin, BigDecimal precoMax);

    List<Veiculo> findByAnoModelo(int anoModelo);

    Optional<Veiculo> findByChassi(String chassi);

    Optional<Veiculo> findByPlaca(String placa);

    List<Veiculo> findByCombustivel(String combustivel);

    List<Veiculo> findByNovo(boolean novo);
}