package com.ex.springboot_backend.mvtcpt.controller;



import com.ex.springboot_backend.abonne.entity.Abonne;
import com.ex.springboot_backend.abonne.repository.AbonneRepository;
import com.ex.springboot_backend.mvtcpt.entity.Mvtcpt;
import com.ex.springboot_backend.mvtcpt.repository.MvtCptRepository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Controller
public class MvtCptController {

    @Autowired
    private MvtCptRepository mvtcptRepository;

    @Autowired
    private AbonneRepository abonneRepository;



    @GetMapping("/mvtcpt/new/{id}")
    public String addMvtcpt(@PathVariable("id") Integer id , Model model) {
         Optional <Abonne> abonneOptional = abonneRepository.findById(id);
         Abonne abonne = null;
         if(abonneOptional.isPresent())
             abonne  = abonneOptional.get();

        Mvtcpt mvtcpt = new Mvtcpt();
        mvtcpt.setAbonne(abonne);

        model.addAttribute("mvtcpt", mvtcpt);
        model.addAttribute("pageTitle", "Create new Mvtcpt");

        return "mvtcpt_form";
    }

    @PostMapping("/mvtcpt/save")
    public String saveMvtcpt(Mvtcpt mvtcpt, RedirectAttributes redirectAttributes) {
        Abonne abonne = new Abonne();
        try {
            mvtcptRepository.save(mvtcpt);
            abonne= abonneRepository.findById(mvtcpt.getAbonne().getIdAb()).get();
            redirectAttributes.addFlashAttribute("message", "The MvtCpt has been saved successfully!");
        } catch (Exception e) {
            redirectAttributes.addAttribute("message", e.getMessage());
        }

        return "redirect:/abonnes?keyword="+abonne.getPolice();
    }

    @GetMapping("/mvtcpt/{id}")
    public String editMvtcpt(@PathVariable("id") Integer id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Mvtcpt mvtcpt = mvtcptRepository.findById(id).get();

            model.addAttribute("mvtcpt", mvtcpt);
            model.addAttribute("pageTitle", "Edit Mvtcpt (ID: " + id + ")");

            return "mvtcpt_form";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("message", e.getMessage());

            return "redirect:/mvtcpt";
        }
    }

    @GetMapping("/mvtcpt/delete/{id}")
    public String deleteMvtcpt(@PathVariable("id") Integer id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Abonne abonne = mvtcptRepository.findById(id).get().getAbonne();
            mvtcptRepository.deleteById(id);

            redirectAttributes.addFlashAttribute("message", "The MvtCpt with id=" + id + " has been deleted successfully!");
            return "redirect:/abonnes?keyword=" + abonne.getPolice();
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("message", e.getMessage());
        }
        return null;
    }





}
