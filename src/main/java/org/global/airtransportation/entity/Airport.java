package org.global.airtransportation.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "airports", schema = "bookings")
public class Airport {
    @Id
    @Column(name = "airport_code", nullable = false, columnDefinition = "bpchar(3)")
    private String airportCode;

    @Column(name = "airport_name", nullable = false, columnDefinition = "text")
    private String airportName;

    @Column(name = "city", nullable = false, columnDefinition = "text")
    private String city;

    @Column(name = "longitude", nullable = false)
    private Double  longitude;

    @Column(name = "latitude", nullable = false)
    private Double  latitude;

    @Column(name = "timezone", nullable = false, columnDefinition = "text")
    private String timezone;

    @OneToMany(mappedBy = "departureAirport")
    private List<Flight> departures;

    @OneToMany(mappedBy = "arrivalAirport")
    private List<Flight> arrivals;
}