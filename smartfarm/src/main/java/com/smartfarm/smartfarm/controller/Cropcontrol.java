package com.smartfarm.smartfarm.controller;

//package com.smartfarm.smartfarm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.smartfarm.smartfarm.entity.Crop;
import com.smartfarm.smartfarm.service.Cropservice;

@Controller
public class Cropcontrol {

    @Autowired
    private Cropservice cropService;

    @GetMapping("/crop")
    public String cropPage(Model model) {
        model.addAttribute("crop", new Crop());
        return "crop_form";
    }

    @PostMapping("/crop")
    public String saveCrop(@ModelAttribute Crop crop) {
        cropService.saveCrop(crop);
        return "redirect:/crop/list";
    }

    @GetMapping("/crop/list")
    public String cropList(Model model) {
        model.addAttribute("crops", cropService.getAllCrops());
        return "crop_list";
    }
}
