package augustosls.simplificado.domain.celulares;

import augustosls.simplificado.domain.Funcionario;
import augustosls.simplificado.domain.celulares.categorias.CatCelulares;
import augustosls.simplificado.domain.celulares.categorias.ResCelulares;
import augustosls.simplificado.domain.celulares.categorias.SubCelulares;
import augustosls.simplificado.dto.celulares.FormCelularesCadastroDTO;
import augustosls.simplificado.enums.EquipeResponsavelEnum;
import augustosls.simplificado.enums.StatusFormularioEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDateTime;

@Table(name = "celulares_central")
@Entity(name = "Celular")
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class FormCelulares {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "analista_id")
    private Funcionario analista;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "funcionario_id")
    private Funcionario funcionario;

    @JoinColumn(name = "telefone")
    private String telefone;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id")
    private CatCelulares categoria;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subcategoria_id")
    private SubCelulares subcategoria;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resolucaoCategoria_id")
    private ResCelulares resolucao;

    @JoinColumn(name = "descricao")
    private String descricao;

    @Enumerated(EnumType.STRING)
    @JoinColumn(name = "equipe")
    private EquipeResponsavelEnum equipe;

    @Enumerated(EnumType.STRING)
    @JoinColumn(name = "status")
    private StatusFormularioEnum status;

    @Column(name = "data", insertable = false, updatable = false)
    private Instant dataAbertura;

    public FormCelulares(FormCelularesCadastroDTO dados, Funcionario analista, Funcionario funcionario, CatCelulares categoria, SubCelulares subcategoria, ResCelulares resolucao) {
        this.analista = analista;
        this.funcionario = funcionario;
        this.categoria = categoria;
        this.subcategoria = subcategoria;
        this.resolucao = resolucao;
        this.telefone = dados.telefone();
        this.descricao = dados.descricao();
        this.equipe = dados.equipe();
        this.status = dados.status();
        this.dataAbertura = LocalDateTime.now();
    }
}
