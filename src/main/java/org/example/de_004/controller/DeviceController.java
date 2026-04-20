package org.example.de_004.controller;

import jakarta.validation.Valid;
import org.example.de_004.dto.DeviceDTO;
import org.example.de_004.model.Device;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.*;

@Controller
@RequestMapping("/device")
public class DeviceController {

    private Long nextId = 3L;

    public static List<Device> devices = new ArrayList<>(
            Arrays.asList(
                    new Device(1L, "Laptop Dell XPS", "Dell", 35.5, null),
                    new Device(2L, "Máy chiếu Sony", "Sony", 22.0, null)
            )
    );

    // ===== LIST =====
    @GetMapping
    public String home(Model model) {
        model.addAttribute("devices", devices);
        return "device-list";
    }

    // ===== ADD VIEW =====
    @GetMapping("/view-add")
    public String viewAdd(Model model) {
        model.addAttribute("deviceDTO", new DeviceDTO());
        return "device-form";
    }

    // ===== ADD HANDLE =====
    @PostMapping("/handle-submit")
    public String handleSubmit(
            @Valid @ModelAttribute DeviceDTO dto,
            BindingResult result
    ) throws IOException {

        if (result.hasErrors()) {
            return "device-form";
        }

        Device d = new Device();
        d.setId(nextId++);
        d.setDeviceName(dto.getDeviceName());
        d.setBrand(dto.getBrand());
        d.setPrice(dto.getPrice());
        d.setDeviceImage(uploadFile(dto.getAvatar()));

        devices.add(d);

        return "redirect:/device";
    }

    // ===== EDIT VIEW =====
    @GetMapping("/view-edit/{id}")
    public String viewEdit(@PathVariable("id") Long id, Model model) {

        Device d = devices.stream()
                .filter(x -> x.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (d == null) return "redirect:/device";

        DeviceDTO dto = new DeviceDTO();
        dto.setId(d.getId());
        dto.setDeviceName(d.getDeviceName());
        dto.setBrand(d.getBrand());
        dto.setPrice(d.getPrice());
        dto.setOldImage(d.getDeviceImage());

        model.addAttribute("deviceDTO", dto);

        return "device-form-edit";
    }

    // ===== EDIT HANDLE =====
    @PostMapping("/handle-edit")
    public String handleEdit(
            @Valid @ModelAttribute DeviceDTO dto,
            BindingResult result
    ) throws IOException {

        if (result.hasErrors()) {
            return "device-form-edit";
        }

        for (Device d : devices) {
            if (d.getId().equals(dto.getId())) {

                d.setDeviceName(dto.getDeviceName());
                d.setBrand(dto.getBrand());
                d.setPrice(dto.getPrice());

                if (dto.getAvatar() != null && !dto.getAvatar().isEmpty()) {
                    d.setDeviceImage(uploadFile(dto.getAvatar()));
                }
            }
        }

        return "redirect:/device";
    }

    // ===== DELETE (FIX PATHVARIABLE CHUẨN) =====
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        devices.removeIf(d -> d.getId().equals(id));
        return "redirect:/device";
    }

    // ===== SEARCH (FIX LỖI 500) =====
    @GetMapping("/search")
    public String search(
            @RequestParam(value = "keyword", required = false) String keyword,
            Model model) {

        List<Device> result;

        if (keyword == null || keyword.isBlank()) {
            result = devices;
        } else {
            String k = keyword.toLowerCase();

            result = devices.stream()
                    .filter(d ->
                            d.getDeviceName().toLowerCase().contains(k)
                                    || d.getBrand().toLowerCase().contains(k)
                    )
                    .toList();
        }

        model.addAttribute("devices", result);
        model.addAttribute("keyword", keyword);

        return "device-list";
    }

    private String uploadFile(MultipartFile file) throws IOException {

        String path = "D:\\HN_KS24B_CNTT4_NguyenVanAnh\\De_004\\";

        if(file == null || file.isEmpty()){
            return "";
        }

        File dir = new File(path);
        if(!dir.exists()){
            dir.mkdirs();
        }

        String fileName = file.getOriginalFilename();

        File saveFile = new File(path + fileName);
        file.transferTo(saveFile);

        return "/images/" + fileName;
    }
}