package augustosls.simplificado.domain.celulares.categorias;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Table(name = "celulares_subcategorias")
@Entity(name = "Celular_subcategorias")
@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
public class SubCelulares {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @ManyToOne @JoinColumn(name = "categoria_id")
    private CatCelulares categoria;

    @OneToMany(mappedBy = "subcategoria")
    private List<ResCelulares> resolucoes;
}
