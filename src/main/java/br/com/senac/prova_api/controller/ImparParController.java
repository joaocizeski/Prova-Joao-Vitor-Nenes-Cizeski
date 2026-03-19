package br.com.senac.prova_api.controller;

import br.com.senac.prova_api.dtos.ImparParDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/prova")
@CrossOrigin
public class ImparParController {

    @GetMapping("/validarNumero")
    public ResponseEntity<ImparParDto> ImparPar(
            @RequestParam double numero) {

        double restoDivisao;
        String imparPar;

        if (numero % 2 == 0) {
            restoDivisao=0;
            imparPar="Par";
        } else {
            restoDivisao = numero % 2;
            imparPar="Impar";
        }

        ImparParDto resposta = new ImparParDto();

        resposta.setRestoDivisao(restoDivisao);
        resposta.setImparPar(imparPar);

        return ResponseEntity.ok(resposta);


    }

}

