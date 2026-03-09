package com.example.BusTicket.entity;


import jakarta.persistence.*;

@Entity
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String passengerName;
    private String busNumber;
    private String source;
    private String destination;
    private String seatNumber;
    private String travelDate;

    public Ticket(){}
    
    public Integer getId(){ return id; }
    public void setId(Integer id){ this.id=id; }

    public String getPassengerName(){ return passengerName; }
    public void setPassengerName(String passengerName){ this.passengerName=passengerName; }

    public String getBusNumber(){ return busNumber; }
    public void setBusNumber(String busNumber){ this.busNumber=busNumber; }

    public String getSource(){ return source; }
    public void setSource(String source){ this.source=source; }

    public String getDestination(){ return destination; }
    public void setDestination(String destination){ this.destination=destination; }

    public String getSeatNumber(){ return seatNumber; }
    public void setSeatNumber(String seatNumber){ this.seatNumber=seatNumber; }

    public String getTravelDate(){ return travelDate; }
    public void setTravelDate(String travelDate){ this.travelDate=travelDate; }
}

