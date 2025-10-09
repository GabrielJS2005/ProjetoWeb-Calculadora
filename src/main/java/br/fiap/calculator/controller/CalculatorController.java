package br.fiap.calculator.controller;

import br.fiap.calculator.service.CalculatorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

@Controller
public class CalculatorController {

    private CalculatorService service;

    public CalculatorController(CalculatorService service) {
        this.service = service;
    }

    @PostMapping("/calcular")
    public String calcular(@RequestParam String valor1, @RequestParam String valor2, @RequestParam String operacao,
                           Model model) {

        BigDecimal resultado = null;
        String erro = "";

        try {

            resultado = service.calcular(valor1, valor2, operacao);

        } catch (Exception e) {

            erro = e.getMessage();

        }

        model.addAttribute("resultado", resultado);
        model.addAttribute("erro", erro);
        model.addAttribute("valor1", valor1);
        model.addAttribute("valor2", valor2);
        model.addAttribute("operacao", operacao);

        return ("index");

    }

}// class
