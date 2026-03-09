package com.example.BusTicket.service;


import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.BusTicket.entity.Ticket;
import com.example.BusTicket.repository.TicketRepository;


@Service
public class TicketService {

    @Autowired
    private TicketRepository repo;

    // CREATE with seat check
    public String bookTicket(Ticket t){

        Ticket existing = repo.findByBusNumberAndSeatNumber(
                t.getBusNumber(),
                t.getSeatNumber()
        );

        if(existing != null){
            return "Seat already booked!";
        }

        repo.save(t);
        return "Ticket booked successfully";
    }

    // READ ALL
    public List<Ticket> getAll(){
        return repo.findAll();
    }

    // GET BY BUS NUMBER
    public List<Ticket> getByBus(String bus){
        return repo.findByBusNumber(bus);
    }

    // DELETE
    public String delete(int id){
        repo.deleteById(id);
        return "Ticket cancelled";
    }
}
