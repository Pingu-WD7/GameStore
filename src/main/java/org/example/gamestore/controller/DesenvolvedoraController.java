package org.example.gamestore.controller;

import org.example.gamestore.model.Desenvolvedora;
import org.example.gamestore.service.DesenvolvedoraService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/desenvolvedora")
public class DesenvolvedoraController {

    private final DesenvolvedoraService service;

}
