package augustosls.simplificado.domain.celulares.categorias;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "subcategorias_celulares")
@Entity(name = "Subcategoria_celular")
@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
public class SubcategoriasCelulares {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    // @OneToMany resolucoes??
}
