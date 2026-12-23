package augustosls.simplificado.domain.celulares.categorias;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "celulares_resolucoes")
@Entity(name = "Celular_resolucoes")
@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
public class ResCelulares {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @ManyToOne @JoinColumn(name = "subcategoria_id")
    private SubCelulares subcategoria;
}
