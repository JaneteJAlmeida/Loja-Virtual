package workspeace.lojavirtual.catalogo.domain;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "promocoes")
@Getter
@NoArgsConstructor
public class Promocao {
    @Id
    @Column(length = 40)
    private String codigo;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private int quantidadeLote;

    @Column(nullable = false)
    private int quantidadePaga;

    @Column(precision = 12, scale = 2)
    private BigDecimal valorLote;

    public Promocao(String codigo, String nome, int quantidadeLote, int quantidadePaga, BigDecimal valorLote){
        this.codigo = codigo;
        this.nome = nome;
        this.quantidadeLote = quantidadeLote;
        this.quantidadePaga = quantidadePaga;
        this.valorLote = valorLote;

    }


}

