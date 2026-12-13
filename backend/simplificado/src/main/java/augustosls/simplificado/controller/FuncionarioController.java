package augustosls.simplificado.controller;

import augustosls.simplificado.dto.funcionario.FuncionarioAtualizarDadosDTO;
import augustosls.simplificado.dto.funcionario.FuncionarioCadastrarDTO;
import augustosls.simplificado.dto.funcionario.FuncionarioListarDTO;
import augustosls.simplificado.service.FuncionarioService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {

        @Autowired
        private FuncionarioService service;

        @PostMapping
        @Transactional
        public ResponseEntity cadastrar(@RequestBody @Valid FuncionarioCadastrarDTO dados){
            return ResponseEntity.ok(service.cadastrar(dados));
        }

        @PutMapping
        @Transactional
        public ResponseEntity atualizar(@RequestBody @Valid FuncionarioAtualizarDadosDTO dados){
            return ResponseEntity.ok(service.atualizar(dados));
        }

        @GetMapping
        public ResponseEntity<Page<FuncionarioListarDTO>> listar(Pageable pageable){
            return ResponseEntity.ok(service.listar(pageable));
        }
}
