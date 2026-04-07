package com.br.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.br.ArmasBranca;
import com.br.repository.ArmasBrancaRepository;
import com.br.exception.ResourceNotFoundException;

@RestController
@RequestMapping("/carmas-brancas")
@CrossOrigin(origins = "*")
public class ArmasBrancaController {

    @Autowired
    private ArmasBrancaRepository brancaRepository;

    //Listar produtos em ordem crescente através do ID
    @GetMapping("/listar") 
    public List<ArmasBranca> listar() {
        return this.brancaRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    //Método busca informações de um produto através do ID
    @GetMapping("/consultar/{id}")
    public ResponseEntity<ArmasBranca> consultar(@PathVariable Long id) {
        ArmasBranca arma = this.brancaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado: " + id));
        return ResponseEntity.ok(arma); 
    }

    //Método para salvar novos produtos no banco de dados
    @PostMapping("/inserir")
    public ArmasBranca inserir(@RequestBody ArmasBranca arma) {
        return this.brancaRepository.save(arma);
    }
   
    //Método para atualizar dados (campos) do produto no banco
    @PutMapping("/alterar/{id}")
    public ResponseEntity<ArmasBranca> alterar(@PathVariable Long id, @RequestBody ArmasBranca detalhes) { 
        ArmasBranca arma = this.brancaRepository.findById(id)    
             .orElseThrow(() -> new ResourceNotFoundException("Não encontramos o ID: " + id));
       
        //Atualiza atributos com base nos dados do JSON - Agora com Preço e Estoque
        arma.setTipo(detalhes.getTipo());
        arma.setMaterialLamina(detalhes.getMaterialLamina());
        arma.setPrecoVenda(detalhes.getPrecoVenda()); 
        arma.setQuantidadeEstoque(detalhes.getQuantidadeEstoque()); 
        arma.setPossuiBainha(detalhes.isPossuiBainha());
        arma.setDataEntrada(detalhes.getDataEntrada());

        return ResponseEntity.ok(this.brancaRepository.save(arma));
    }

    //Método para remover registro de produtos do banco de dados
    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<String> excluir(@PathVariable Long id) { 
        ArmasBranca arma = this.brancaRepository.findById(id) //Verifica se o ID existe antes de realizar a exclusão      
                .orElseThrow(() -> new ResourceNotFoundException("Não encontramos o ID: " + id));

        this.brancaRepository.delete(arma); //Deleta dados no SQL
        return ResponseEntity.ok("Produto excluído com sucesso!");
    }
}