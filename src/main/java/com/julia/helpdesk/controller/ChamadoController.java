package com.julia.helpdesk.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.julia.helpdesk.model.Chamado;
import com.julia.helpdesk.service.ChamadoService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/chamados")
public class ChamadoController {

    private final ChamadoService service;

    public ChamadoController(ChamadoService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("chamados", service.listar());
        return "chamados/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("chamado", new Chamado());
        return "chamados/form";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable String id, Model model) {
        model.addAttribute("chamado", service.buscarPorId(id));
        return "chamados/form";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute Chamado chamado, BindingResult result) {
        if (result.hasErrors()) {
            return "chamados/form";
        }
        service.salvar(chamado);
        return "redirect:/chamados";
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable String id) {
        service.excluir(id);
        return "redirect:/chamados";
    }
}