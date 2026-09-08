package ifrn.pi.eventos.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class IndexController {

    @GetMapping("/")
    public String index() {
        System.out.println("Chamou o método index");
        return "home";
    }

    @GetMapping("/cadastrarEvento")
    public String cadastrarEvento() {
        System.out.println("Chamou o método cadastrarEvento");
        return "eventoCadastrado";
    }

    @PostMapping("/cadastrarEvento")
    public String cadastrarEventoPost(String nome, String local, String data, String horario) {

        System.out.println("Nome: " + nome);
        System.out.println("Local: " + local);
        System.out.println("Data: " + data);
        System.out.println("Horário: " + horario);

        return "eventoCadastrado";
    }
}
