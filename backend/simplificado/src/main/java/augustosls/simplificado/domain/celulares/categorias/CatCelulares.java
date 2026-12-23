package augustosls.simplificado.domain.celulares.categorias;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Table(name = "celulares_categorias")
@Entity(name = "Celular_categoria")
@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
public class CatCelulares {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @OneToMany(mappedBy = "categoria", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<SubCelulares> subcategorias;
}
