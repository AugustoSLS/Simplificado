package augustosls.simplificado.domain.celulares.categorias;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "resolucoes_celulares")
@Entity(name = "Resolucao_celular")
@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
public class ResolucoesCelulares {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    // @ManyToOne sub?
}
