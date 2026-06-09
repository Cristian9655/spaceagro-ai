package br.com.fiap.spaceagro.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@Table(name = "tb_alerta")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Alerta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_alerta")
    private Long id;

    @NotBlank(message = "O título do alerta é obrigatório")
    @Column(nullable = false, length = 100)
    private String titulo;

    @NotBlank(message = "A descrição do alerta é obrigatória")
    @Column(nullable = false, length = 500)
    private String descricao;

    @Column(length = 30)
    private String severidade;

    @Column(length = 30)
    private String status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_fazenda")
    @JsonIgnoreProperties("alertas")
    private Fazenda fazenda;
}