package com.example.BusTicket.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BusTicket.entity.Ticket;


public interface TicketRepository extends JpaRepository<Ticket,Integer>{

    // find tickets by bus number
    List<Ticket> findByBusNumber(String busNumber);

    // check seat already booked
    Ticket findByBusNumberAndSeatNumber(String busNumber,String seatNumber);
}
