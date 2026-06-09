package br.com.fiap.spaceagro.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@Table(name = "tb_cultura")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Cultura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cultura")
    private Long id;

    @NotBlank(message = "O nome da cultura é obrigatório")
    @Column(nullable = false, length = 100)
    private String nome;

    @NotBlank(message = "O tipo da cultura é obrigatório")
    @Column(nullable = false, length = 50)
    private String tipo;

    @Positive(message = "A área plantada deve ser maior que zero")
    @Column(nullable = false)
    private Double areaPlantada;

    @Column(length = 50)
    private String status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_fazenda")
    @JsonIgnoreProperties("culturas")
    private Fazenda fazenda;
}