package com.br.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.br.Usuario;
import com.br.repository.UsuarioRepository;
import com.br.exception.ResourceNotFoundException;

@RestController
@RequestMapping("/cusuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // Listar usuários em ordem alfabética através do nome
    @GetMapping("/listar")
    public List<Usuario> listar() {
        return this.usuarioRepository.findAll(Sort.by(Sort.Direction.ASC, "nome"));
    }

    // Método busca informações de um usuário através do ID
    @GetMapping("/consultar/{id}")
    public ResponseEntity<Usuario> consultar(@PathVariable Long id) {
        Usuario usuario = this.usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Não encontrado ID: " + id));
        return ResponseEntity.ok(usuario);
    }

    // Método para salvar novos usuários no banco de dados
    @PostMapping("/inserir")
    public Usuario inserir(@RequestBody Usuario usuario) {
        return this.usuarioRepository.save(usuario);
    }

    // Método para atualizar dados (campos) do usuário no banco
    @PutMapping("/alterar/{id}")
    public ResponseEntity<Usuario> alterar(@PathVariable Long id, @RequestBody Usuario detalhes) {
        Usuario usuario = this.usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Não encontrado para atualizar ID: " + id));

        // Atualiza atributos com base nos dados do JSON
        usuario.setNome(detalhes.getNome());
        usuario.setEmail(detalhes.getEmail());
        usuario.setSenha(detalhes.getSenha());
        usuario.setCpf(detalhes.getCpf()); 
        usuario.setAdministrador(detalhes.isAdministrador());
        usuario.setIdade(detalhes.getIdade());
        usuario.setDataCadastro(detalhes.getDataCadastro());

        // Salva as alterações e retorna o objeto diretamente, mantendo o padrão dos outros controllers
        return ResponseEntity.ok(this.usuarioRepository.save(usuario));
    }

    // Método para remover cadastro de usuário do banco de dados
    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<String> excluir(@PathVariable Long id) {
        Usuario usuario = this.usuarioRepository.findById(id) //Verifica se o ID existe antes de realizar a exclusão 
                .orElseThrow(() -> new ResourceNotFoundException("Não encontrado para excluir ID: " + id));

        this.usuarioRepository.delete(usuario); //Deleta dados no SQL
        return ResponseEntity.ok("Usuário de ID " + id + " excluído com sucesso!");
    }
}