package augustosls.simplificado.domain;

import augustosls.simplificado.enums.EquipeResponsavelEnum;
import augustosls.simplificado.enums.StatusFormularioEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Table(name = "")
@Entity(name = "")
@Getter
@AllArgsConstructor
public class BaseFormularios {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // funcionario logado no sistema
    @ManyToOne(fetch = FetchType.LAZY)
    // possivelmente sera a coluna Analista
    @JoinColumn(name = "")
    // hmm? Analista analista?
    private Funcionario analista;

    @ManyToOne(fetch = FetchType.LAZY)
    // funcionario para qual eh o formulario
    @JoinColumn(name = "")
    private Funcionario beneficiario;

    private String telefone;

    //categorias e sub
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "")
    // CategoriaOpcao categoria ->>> uma tabela para cada fila de atendimento
    private String categoria;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "")
    // mesma coisa
    private String subcategoria;

    private String descricao;

    // equipe responsavel pela abertura do chamado
    @Enumerated(EnumType.STRING)
    private EquipeResponsavelEnum equipe;

    @Enumerated(EnumType.STRING)
    private StatusFormularioEnum status;

}



