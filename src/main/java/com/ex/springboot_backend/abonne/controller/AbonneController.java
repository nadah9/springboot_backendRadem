package com.ex.springboot_backend.abonne.controller;

import com.ex.springboot_backend.abonne.entity.Abonne;
import com.ex.springboot_backend.abonne.repository.AbonneRepository;


import com.ex.springboot_backend.agence.entity.Agence;
import com.ex.springboot_backend.agence.repository.AgenceRepository;
import com.ex.springboot_backend.etude.repository.EtudeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;


@Controller
public class AbonneController {

    @Autowired
    private AbonneRepository abonneeRepository;

    @Autowired
    private EtudeRepository etudeRepository;

    @ Autowired
    private AgenceRepository agenceRepository;

    @GetMapping("/abonnes")
    //@PreAuthorize("hasRole('ROLE_USER')")
    public String getAll(Model model, @RequestParam(required = false) String keyword,
                         @RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "1") int size) {
        try {
            List<Abonne> abonnes = new ArrayList<Abonne>();
            Pageable paging = PageRequest.of(page - 1, size);

            Page<Abonne> pageAb;
            if (keyword == null) {
                pageAb = abonneeRepository.findAll(paging);
            } else {
                pageAb = abonneeRepository.findByPoliceContainingIgnoreCase(keyword, paging);
                model.addAttribute("keyword", keyword);
            }

           abonnes = pageAb.getContent();

            model.addAttribute("abonnes", abonnes);
            model.addAttribute("currentPage", pageAb.getNumber() + 1);
            model.addAttribute("totalItems", pageAb.getTotalElements());
            model.addAttribute("totalPages", pageAb.getTotalPages());
            model.addAttribute("pageSize", size);
        } catch (Exception e) {
            model.addAttribute("message", e.getMessage());
        }

        return "abonnes";
    }

    @GetMapping("/abonnes/new")
    public String addAbonne(Model model) {
        Abonne abonne = new Abonne();

        model.addAttribute("abonne", abonne);
        model.addAttribute("pageTitle", "Create new abonne");

        List<Agence> options =new ArrayList<>();
        options= agenceRepository.findAll();
        model.addAttribute("options", options);


        return "abonne_form";
    }

    @PostMapping("/abonnes/save")
    public String saveAbonne(Abonne abonne, RedirectAttributes redirectAttributes) {
        try {
            if (!abonne.getEtude().getNumeroTrv().equals("") ){
                abonne.getEtude().setAbonne(null);
            }
            else {
                String police=abonne.getEtude().getAbonne().getPolice();
                Abonne abonneResult = abonneeRepository.findByPoliceContainingIgnoreCase(police);
                abonne.getEtude().setAbonne(abonneResult);
            }

            etudeRepository.save(abonne.getEtude());
           abonneeRepository.save(abonne);

            redirectAttributes.addFlashAttribute("message", "The Abonne has been saved successfully!");
        } catch (Exception e) {
            redirectAttributes.addAttribute("message", e.getMessage());
        }

        return "redirect:/abonnes?keyword="+abonne.getPolice();
    }

    @GetMapping("/abonnes/{id}")
    public String editAbonne(@PathVariable("id") Integer id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Abonne abonne = abonneeRepository.findById(id).get();


            model.addAttribute("abonne", abonne);
            model.addAttribute("pageTitle", "Edit Abonne (ID: " + id + ")");

            List<Agence> options =new ArrayList<>();
            options= agenceRepository.findAll();
            model.addAttribute("options", options);

            return "abonne_form";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("message", e.getMessage());

            return "redirect:/abonnes";
        }
    }

    @GetMapping("/abonnes/delete/{id}")
    public String deleteAbonne(@PathVariable("id") Integer id, Model model, RedirectAttributes redirectAttributes) {
        try {
            abonneeRepository.deleteById(id);

            redirectAttributes.addFlashAttribute("message", "The Abonne with id=" + id + " has been deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("message", e.getMessage());
        }

        return "redirect:/abonnes";
    }





}
