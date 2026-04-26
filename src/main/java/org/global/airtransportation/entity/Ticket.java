package org.global.airtransportation.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "tickets", schema = "bookings")
public class Ticket {

    @Id
    @Column(name = "ticket_no", columnDefinition = "bpchar(13)", nullable = false)
    private String ticketNo;

    @Column(name = "passenger_id", length = 20, nullable = false)
    private String passengerId;

    @Column(name = "passenger_name", nullable = false, columnDefinition = "text")
    private String passengerName;

    @Column(name = "contact_data", columnDefinition = "jsonb")
    private String contactData;

    @ManyToOne(optional = false)
    @JoinColumn(name = "book_ref", nullable = false)
    private Booking booking;

    @OneToMany(mappedBy = "ticket")
    private List<TicketFlight> ticketFlights;

}