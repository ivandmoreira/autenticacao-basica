package br.com.estudos.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HttpController {

  @GetMapping("/public")
  public String publicRoute() {
    return "<h1>Rota Publica<h1>";
  }

  @GetMapping("/private")
  public String privateRoute() {
    return "<h1>Rota Privada<h1>";
  }
}
