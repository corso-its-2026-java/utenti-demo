package com.its.utentidemo.controller;

import com.its.utentidemo.entity.Utente;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api")
public class UtenteController {

    List<Utente> utenti = new ArrayList<>();
    public UtenteController() {

        utenti.add(new Utente(1, "Guido", "Bianchi"));
        utenti.add(new Utente(2, "Mario", "Rossi"));
    }

    //Chiamata GET
    @GetMapping("/utenti")
    public List<Utente> getAll() {

        return utenti;
    }


    @GetMapping("/utenti-aggiornato")
    public ResponseEntity<List<Utente>> getUtenti(){

        return new ResponseEntity<>(utenti, HttpStatus.OK);
    }



    //Chiamata POST
    @PostMapping("/salva-utente")
    public Utente create(
            @RequestBody Utente utente) {

        utenti.add(utente);

        return utente;
    }

    @PostMapping("/salva-utente-aggiornato")
    public ResponseEntity<Utente> createUtente(
            @RequestBody Utente utente) {

        utenti.add(utente);

        return new ResponseEntity<>(utente, HttpStatus.OK);
    }

}
