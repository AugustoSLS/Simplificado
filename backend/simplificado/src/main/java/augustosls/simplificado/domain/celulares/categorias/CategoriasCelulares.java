package augustosls.simplificado.domain.celulares.categorias;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "celulares_categorias")
@Entity(name = "Celular_categoria")
@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
public class CategoriasCelulares {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    // relação @OneToMany??
}
