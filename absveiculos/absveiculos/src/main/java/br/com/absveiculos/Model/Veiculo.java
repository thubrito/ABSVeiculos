package br.com.absveiculos.Model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;


@Entity
@Table(name = "veiculo")
public class Veiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 17)
    private String chassi;

    @Column(unique = true)
    private String placa;


    @Column(nullable = false)
    private String marca;

    @Column(nullable = false)
    private String modelo;

    private String versao;

    @Column(name = "ano_fabricacao", nullable = false)
    private int anoFabricacao;

    @Column(name = "ano_modelo", nullable = false)
    private int anoModelo;

    private String cor;
    private String combustivel;
    private String cambio;

    private boolean novo;
    private int quilometragem;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusVeiculo status;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;

    @Column(name = "data_entrada", nullable = false)
    private LocalDate dataEntrada;

    public enum StatusVeiculo {
        DISPONIVEL,
        RESERVADO,
        VENDIDO,
        EM_REVISAO
    }

    public Veiculo() {}

    public Veiculo(Long id, String chassi, String placa, String marca, String modelo,
                   String versao, int anoFabricacao, int anoModelo, String cor,
                   String combustivel, String cambio, boolean novo, int quilometragem,
                   StatusVeiculo status, BigDecimal preco, LocalDate dataEntrada) {
        this.id = id;
        this.chassi = chassi;
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.versao = versao;
        this.anoFabricacao = anoFabricacao;
        this.anoModelo = anoModelo;
        this.cor = cor;
        this.combustivel = combustivel;
        this.cambio = cambio;
        this.novo = novo;
        this.quilometragem = quilometragem;
        this.status = status;
        this.preco = preco;
        this.dataEntrada = dataEntrada;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getChassi() { return chassi; }
    public void setChassi(String chassi) { this.chassi = chassi; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getVersao() { return versao; }
    public void setVersao(String versao) { this.versao = versao; }

    public int getAnoFabricacao() { return anoFabricacao; }
    public void setAnoFabricacao(int anoFabricacao) { this.anoFabricacao = anoFabricacao; }

    public int getAnoModelo() { return anoModelo; }
    public void setAnoModelo(int anoModelo) { this.anoModelo = anoModelo; }

    public String getCor() { return cor; }
    public void setCor(String cor) { this.cor = cor; }

    public String getCombustivel() { return combustivel; }
    public void setCombustivel(String combustivel) { this.combustivel = combustivel; }

    public String getCambio() { return cambio; }
    public void setCambio(String cambio) { this.cambio = cambio; }

    public boolean isNovo() { return novo; }
    public void setNovo(boolean novo) { this.novo = novo; }

    public int getQuilometragem() { return quilometragem; }
    public void setQuilometragem(int quilometragem) { this.quilometragem = quilometragem; }

    public StatusVeiculo getStatus() { return status; }
    public void setStatus(StatusVeiculo status) { this.status = status; }

    public BigDecimal getPreco() { return preco; }
    public void setPreco(BigDecimal preco) { this.preco = preco; }

    public LocalDate getDataEntrada() { return dataEntrada; }
    public void setDataEntrada(LocalDate dataEntrada) { this.dataEntrada = dataEntrada; }

    @Override
    public String toString() {
        return marca + " " + modelo + " " + versao + " (" + anoModelo + ") - " + cor
                + " | R$ " + preco + " | " + status;
    }
}