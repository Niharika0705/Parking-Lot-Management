package com.example.ParkingLotManagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parking")
public class ParkingLotController {

    @Autowired
    private ParkingLotService parkingLotService;

    @GetMapping("/slots")
    public List<ParkingSlot> getAllParkingSlots() {
        return parkingLotService.getAllParkingSlots();
    }

    @PostMapping("/slots")
    public ParkingSlot addParkingSlot(@RequestBody ParkingSlot parkingSlot) {
        return parkingLotService.addParkingSlot(parkingSlot);
    }

    @DeleteMapping("/slots/{id}")
    public ResponseEntity<Void> deleteParkingSlot(@PathVariable Long id) {
        parkingLotService.deleteParkingSlot(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/checkin")
    public Ticket checkInVehicle(@RequestBody Vehicle vehicle, @RequestParam Long parkingSlotId) {
        return parkingLotService.checkInVehicle(vehicle, parkingSlotId);
    }

    @PostMapping("/checkout/{ticketId}")
    public Ticket checkOutVehicle(@PathVariable Long ticketId) {
        return parkingLotService.checkOutVehicle(ticketId);
    }

    @GetMapping("/tickets")
    public List<Ticket> getAllTickets() {
        return parkingLotService.getAllTickets();
    }
}
