package com.btvn.hackathon.controller;

import com.btvn.hackathon.model.Device;
import com.btvn.hackathon.service.DeviceService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/devices")
public class DeviceController {
    @Autowired
    private DeviceService service;

    @GetMapping
    public String list(Model model,
                       @RequestParam(value = "keyword",required = false) String keyword,
                       @RequestParam(value = "brand",required = false) String brand) {

        List<Device> list = service.search(keyword, brand);
        model.addAttribute("list", list);
        return "list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("device", new Device());
        return "form";
    }

    @PostMapping("/add")
    public String save(@Valid @ModelAttribute("device") Device m,
                       BindingResult result,
                       @RequestParam("file") MultipartFile file) throws IOException {

        if (result.hasErrors()) {
            return "form";
        }

        if (file != null && !file.isEmpty()) {
            String name = file.getOriginalFilename();
            file.transferTo(new File("E:/HK3_RA/java_web/hack/Hackathon/uploads/" + name));
            m.setDeviceImage(name);
        }

        service.save(m);
        return "redirect:/devices";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model) {
        model.addAttribute("device", service.findById(id));
        return "form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        service.delete(id);
        return "redirect:/devices";
    }

}
