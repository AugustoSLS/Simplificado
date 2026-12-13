package augustosls.simplificado.controller;

import augustosls.simplificado.dto.departamento.DepartamentoCadastroDTO;
import augustosls.simplificado.dto.departamento.DepartamentoListarDTO;
import augustosls.simplificado.service.DepartamentoService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/departamentos")
public class DepartamentoController {

    @Autowired
    private DepartamentoService service;

    @PostMapping
    @Transactional
    public ResponseEntity cadastrar(@RequestBody @Valid DepartamentoCadastroDTO dados){
        return ResponseEntity.ok(service.cadastrar(dados));
    }

    @GetMapping
    public ResponseEntity<Page<DepartamentoListarDTO>> listar(Pageable page){
        return ResponseEntity.ok(service.listar(page));
    }
}
