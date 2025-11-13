package com.example.ParkingLotManagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ParkingLotService {

    @Autowired
    private ParkingSlotRepository parkingSlotRepository;

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private TicketRepository ticketRepository;

    public List<ParkingSlot> getAllParkingSlots() {
        return parkingSlotRepository.findAll();
    }

    public Optional<ParkingSlot> getParkingSlotById(Long id) {
        return parkingSlotRepository.findById(id);
    }

    public ParkingSlot addParkingSlot(ParkingSlot parkingSlot) {
        return parkingSlotRepository.save(parkingSlot);
    }

    public void deleteParkingSlot(Long id) {
        parkingSlotRepository.deleteById(id);
    }

    public Ticket checkInVehicle(Vehicle vehicle, Long parkingSlotId) {
        ParkingSlot parkingSlot = parkingSlotRepository.findById(parkingSlotId).orElseThrow(() -> new RuntimeException("Parking slot not found"));
        if (parkingSlot.isOccupied()) {
            throw new RuntimeException("Parking slot is already occupied");
        }
        parkingSlot.setOccupied(true);
        parkingSlotRepository.save(parkingSlot);

        vehicleRepository.save(vehicle);

        Ticket ticket = new Ticket();
        ticket.setVehicle(vehicle);
        ticket.setParkingSlot(parkingSlot);
        ticket.setCheckInTime(LocalDateTime.now());
        return ticketRepository.save(ticket);
    }

    public Ticket checkOutVehicle(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId).orElseThrow(() -> new RuntimeException("Ticket not found"));
        ticket.setCheckOutTime(LocalDateTime.now());

        ParkingSlot parkingSlot = ticket.getParkingSlot();
        parkingSlot.setOccupied(false);
        parkingSlotRepository.save(parkingSlot);

        return ticketRepository.save(ticket);
    }

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }
}
