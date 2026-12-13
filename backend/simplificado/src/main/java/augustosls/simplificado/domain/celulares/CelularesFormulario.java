package augustosls.simplificado.domain.celulares;

import augustosls.simplificado.domain.Funcionario;
import augustosls.simplificado.domain.celulares.categorias.CategoriasCelulares;
import augustosls.simplificado.domain.celulares.categorias.ResolucoesCelulares;
import augustosls.simplificado.domain.celulares.categorias.SubcategoriasCelulares;
import augustosls.simplificado.enums.EquipeResponsavelEnum;
import augustosls.simplificado.enums.StatusFormularioEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Table(name = "celulares_central")
@Entity(name = "Celular")
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class CelularesFormulario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // funcionario logado no sistema
    @ManyToOne(fetch = FetchType.LAZY)
    // possivelmente sera a coluna Analista
    @JoinColumn(name = "analista_id")
    private Funcionario analista;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "funcionario_id")
    private Funcionario funcionario;

    private String telefone;

    //categorias e sub
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id")
    // CategoriaOpcao categoria ->>> uma tabela para cada fila de atendimento
    // Tem que criar um objeto para cada categoria no service
    private CategoriasCelulares categoria;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subcategoria_id")
    // mesma coisa
    private SubcategoriasCelulares subcategoria;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resolucaoCategoria_id")
    private ResolucoesCelulares resolucaoCategoria;

    private String descricao;

    // equipe responsavel pela abertura do chamado
    @Enumerated(EnumType.STRING)
    private EquipeResponsavelEnum equipe;

    @Enumerated(EnumType.STRING)
    private StatusFormularioEnum status;

    // Não passar pelo dto
    private LocalDateTime dataAbertura;
}
