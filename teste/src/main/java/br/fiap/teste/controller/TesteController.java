package br.fiap.teste.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class TesteController {

    @GetMapping("/saudacao")
    public Map<String, String> saudacao(@RequestParam(defaultValue = "Fiap") String nome){
        return Map.of("saudacao", "Olá, " +  nome);
    }

    @GetMapping("/divisao")
    public Map<String, Double> divisao(int a, int b){
        if(b == 0){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Não existe divisão por zero");
        }
        return Map.of("resultado", (double)a / b);
    }
}
