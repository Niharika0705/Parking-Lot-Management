package com.example.ParkingLotManagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebController {

    @Autowired
    private ParkingLotService parkingLotService;

    @GetMapping("/")
    public String home(Model model) {
        return "index";
    }

    @GetMapping("/parking-slots")
    public String viewParkingSlots(Model model) {
        model.addAttribute("parkingSlots", parkingLotService.getAllParkingSlots());
        return "parking-slots";
    }

    @GetMapping("/add-parking-slot")
    public String showAddParkingSlotForm(Model model) {
        model.addAttribute("parkingSlot", new ParkingSlot());
        return "add-parking-slot";
    }

    @PostMapping("/add-parking-slot")
    public String addParkingSlot(@ModelAttribute ParkingSlot parkingSlot) {
        parkingLotService.addParkingSlot(parkingSlot);
        return "redirect:/parking-slots";
    }
    
    @PostMapping("/parking-slots/{id}")
    public String deleteParkingSlot(@PathVariable Long id) {
        parkingLotService.deleteParkingSlot(id);
        return "redirect:/parking-slots";
    }

    @GetMapping("/check-in")
    public String showCheckInForm(Model model) {
        model.addAttribute("vehicle", new Vehicle());
        model.addAttribute("parkingSlots", parkingLotService.getAllParkingSlots().stream()
            .filter(slot -> !slot.isOccupied())
            .toList());
        return "check-in";
    }

    @PostMapping("/check-in")
    public String checkInVehicle(@ModelAttribute Vehicle vehicle, @RequestParam Long parkingSlotId) {
        parkingLotService.checkInVehicle(vehicle, parkingSlotId);
        return "redirect:/tickets";
    }

    @GetMapping("/tickets")
    public String viewAllTickets(Model model) {
        model.addAttribute("tickets", parkingLotService.getAllTickets());
        return "tickets";
    }

    @GetMapping("/check-out/{id}")
    public String checkOutVehicle(@PathVariable Long id) {
        parkingLotService.checkOutVehicle(id);
        return "redirect:/tickets";
    }
}