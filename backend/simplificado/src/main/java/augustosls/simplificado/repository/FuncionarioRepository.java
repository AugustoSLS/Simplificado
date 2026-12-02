package augustosls.simplificado.repository;

import augustosls.simplificado.domain.Funcionario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {

    @EntityGraph(attributePaths = "departamento")
    Page<Funcionario> findAllByAtivoTrue(Pageable pageable);
}
