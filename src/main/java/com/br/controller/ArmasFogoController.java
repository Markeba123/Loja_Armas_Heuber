package com.br.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.br.ArmasFogo;
import com.br.repository.ArmasFogoRepository;
import com.br.exception.ResourceNotFoundException;

@RestController
@RequestMapping("/carmas-fogo")
@CrossOrigin(origins = "*")
public class ArmasFogoController {

    @Autowired
    private ArmasFogoRepository armaRepository;

    //Listar produtos em ordem crescente através do ID
    @GetMapping("/listar")
    public List<ArmasFogo> listar() {
        return this.armaRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    //Método busca informações de um produto através do ID
    @GetMapping("/consultar/{id}")
    public ResponseEntity<ArmasFogo> consultar(@PathVariable Long id) {
        ArmasFogo arma = this.armaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado: " + id));
        return ResponseEntity.ok(arma);
    }

    //Método para salvar novos produtos no banco de dados
    @PostMapping("/inserir")
    public ArmasFogo inserir(@RequestBody ArmasFogo arma) {
        return this.armaRepository.save(arma);
    }

    //Método para atualizar dados (campos) do produto no banco
    @PutMapping("/alterar/{id}")
    public ResponseEntity<ArmasFogo> alterar(@PathVariable Long id, @RequestBody ArmasFogo detalhesArma) {
        ArmasFogo arma = this.armaRepository.findById(id) //Verifica se há um ID existente para realizar a atualização 
                .orElseThrow(() -> new ResourceNotFoundException("Não encontramos o ID: " + id));

        //Atualiza atributos com base nos dados do JSON
        arma.setModelo(detalhesArma.getModelo());
        arma.setCalibre(detalhesArma.getCalibre());
        arma.setPrecoVenda(detalhesArma.getPrecoVenda());
        arma.setQuantidadeEstoque(detalhesArma.getQuantidadeEstoque());
        arma.setSemiAutomatica(detalhesArma.isSemiAutomatica());
        arma.setDataEntrada(detalhesArma.getDataEntrada());

        ArmasFogo armaAtualizada = this.armaRepository.save(arma);
        return ResponseEntity.ok(armaAtualizada);
    }

    //Método para remover registro de produtos do banco de dados
    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<String> excluir(@PathVariable Long id) {
        ArmasFogo arma = this.armaRepository.findById(id) //Verifica se o ID existe antes de realizar a exclusão
                .orElseThrow(() -> new ResourceNotFoundException("Não encontramos o ID: " + id));

        this.armaRepository.delete(arma); //Deleta dados no SQL
        
        return ResponseEntity.ok("Produto excluído com sucesso!");
    }
}