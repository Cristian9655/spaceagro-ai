package br.com.fiap.spaceagro.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@Table(name = "tb_fazenda")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Fazenda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_fazenda")
    private Long id;

    @NotBlank(message = "O nome da fazenda é obrigatório")
    @Column(nullable = false, length = 100)
    private String nome;

    @NotBlank(message = "A localização é obrigatória")
    @Column(nullable = false, length = 200)
    private String localizacao;

    @Positive(message = "A área deve ser maior que zero")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal areaHectares;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    @JsonIgnoreProperties("fazendas")
    private Usuario usuario;


    @OneToMany(mappedBy = "fazenda", fetch = FetchType.LAZY)
    @JsonIgnoreProperties("fazenda")
    private List<Cultura> culturas = new ArrayList<>();

    @OneToMany(mappedBy = "fazenda", fetch = FetchType.LAZY)
    @JsonIgnoreProperties("fazenda")
    private List<Alerta> alertas = new ArrayList<>();
}