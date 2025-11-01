package com.ex.springboot_backend.agence.controller;

import com.ex.springboot_backend.agence.entity.Agence;
import com.ex.springboot_backend.agence.repository.AgenceRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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
public class AgenceController {

  @Autowired
  private AgenceRepository agenceRepository;

  @GetMapping("/agences")
  public String getAll(Model model, @RequestParam(required = false) String keyword,
      @RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "10") int size) {
    try {
      List<Agence> agences = new ArrayList<Agence>();
      Pageable paging = PageRequest.of(page - 1, size);

      Page<Agence> pageAgc;
      if (keyword == null) {
        pageAgc = agenceRepository.findAll(paging);
      } else {
        pageAgc = agenceRepository.findByNomAgcContainingIgnoreCase(keyword, paging);
        model.addAttribute("keyword", keyword);
      }

      agences = pageAgc.getContent();

      model.addAttribute("agences", agences);
      model.addAttribute("currentPage", pageAgc.getNumber() + 1);
      model.addAttribute("totalItems", pageAgc.getTotalElements());
      model.addAttribute("totalPages", pageAgc.getTotalPages());
      model.addAttribute("pageSize", size);
    } catch (Exception e) {
      model.addAttribute("message", e.getMessage());
    }

    return "agences";
  }

  @GetMapping("/agences/new")
  public String addAgence(Model model) {
   Agence agence = new Agence();

    model.addAttribute("agence", agence);
    model.addAttribute("pageTitle", "Create new agence");

    return "agence_form";
  }

  @PostMapping("/agences/save")
  public String saveAgence(Agence agence, RedirectAttributes redirectAttributes) {
    try {
     agenceRepository.save(agence);

      redirectAttributes.addFlashAttribute("message", "The Agence has been saved successfully!");
    } catch (Exception e) {
      redirectAttributes.addAttribute("message", e.getMessage());
    }

    return "redirect:/agences";
  }

  @GetMapping("/agences/{id}")
  public String editAgence(@PathVariable("id") Integer id, Model model, RedirectAttributes redirectAttributes) {
    try {
      Agence agence = agenceRepository.findById(id).get();

      model.addAttribute("agence", agence);
      model.addAttribute("pageTitle", "Edit Agence (ID: " + id + ")");

      return "agence_form";
    } catch (Exception e) {
      redirectAttributes.addFlashAttribute("message", e.getMessage());

      return "redirect:/agences";
    }
  }


  @GetMapping("/agences/delete/{id}")
  public String deleteAgence(@PathVariable("id") Integer id, Model model, RedirectAttributes redirectAttributes) {
    try {
      agenceRepository.deleteById(id);

      redirectAttributes.addFlashAttribute("message", "The Agence with id=" + id + " has been deleted successfully!");
    } catch (Exception e) {
      redirectAttributes.addFlashAttribute("message", e.getMessage());
    }

    return "redirect:/agences";
  }





}
