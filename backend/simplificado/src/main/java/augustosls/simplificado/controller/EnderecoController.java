package augustosls.simplificado.controller;

import augustosls.simplificado.domain.Endereco;
import augustosls.simplificado.dto.endereco.EnderecoCadastroDTO;
import augustosls.simplificado.dto.endereco.EnderecoListarDTO;
import augustosls.simplificado.service.EnderecoService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/enderecos")
public class EnderecoController {

    @Autowired
    private EnderecoService service;

    @PostMapping
    @Transactional
    public ResponseEntity cadastrar(@RequestBody @Valid EnderecoCadastroDTO dados) {
        return ResponseEntity.ok(service.cadastrar(dados));
    }

    @GetMapping
    public ResponseEntity<Page<EnderecoListarDTO>> listar(Pageable page) {
        return ResponseEntity.ok(service.listar(page));
    }
}
