package com.example.BusTicket.controller;


import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.BusTicket.entity.Ticket;
import com.example.BusTicket.service.TicketService;


@RestController
@RequestMapping("/ticket")
public class TicketController {

    @Autowired
    private TicketService service;

    // BOOK TICKET
    @PostMapping("/book")
    public String book(@RequestBody Ticket t){
        return service.bookTicket(t);
    }

    // GET ALL
    @GetMapping("/all")
    public List<Ticket> all(){
        return service.getAll();
    }

    // SEARCH BY BUS
    @GetMapping("/bus/{busNumber}")
    public List<Ticket> byBus(@PathVariable String busNumber){
        return service.getByBus(busNumber);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id){
        return service.delete(id);
    }
}
