package com.example.projetojogo.controller;

import com.example.projetojogo.dto.IniciarBatalhaRequest;
import com.example.projetojogo.dto.ResultadoTurnoDTO;
import com.example.projetojogo.dto.TurnoRequest;
import com.example.projetojogo.model.Batalha;
import com.example.projetojogo.model.Personagem;
import com.example.projetojogo.service.BatalhaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/batalha")
@CrossOrigin(origins = "*")
public class BatalhaController {

    @Autowired
    private BatalhaService batalhaService;

    @PostMapping("/iniciar")
    public ResponseEntity<ResultadoTurnoDTO> iniciarBatalha(@RequestBody IniciarBatalhaRequest request) {
        if (request.getClasseEscolhida() == null) {
            return ResponseEntity.badRequest().body(null);
        }
        ResultadoTurnoDTO resultado = batalhaService.iniciarBatalha(request.getClasseEscolhida());
        return ResponseEntity.ok(resultado);
    }

    @PutMapping("/turno")
    public ResponseEntity<?> proximoTurno(@RequestBody TurnoRequest request) {
        if ((request.getBatalhaId() == null) || (request.getAcao() == null) || (request.getJogadorId() == null)) {
            return ResponseEntity.badRequest().body("Preencha os campos");
        }
        try {
            ResultadoTurnoDTO resultado = batalhaService.processarTurno(
                    request.getBatalhaId(),
                    request.getJogadorId(),
                    request.getAcao()
            );
            return ResponseEntity.ok(resultado);
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().body("Erro " + e.getMessage());
        }
    }

    @GetMapping("/batalhas")
    public ResponseEntity<List<Batalha>> listarBatalhas() {
        List<Batalha> batalhas = batalhaService.listarTodasBatalhas();
        return ResponseEntity.ok(batalhas);
    }

    @GetMapping("/personagens")
    public ResponseEntity<List<Personagem>> listarPersonagens() {
        List<Personagem> personagens = batalhaService.listarTodosPersonagens();
        return ResponseEntity.ok(personagens);
    }
}
