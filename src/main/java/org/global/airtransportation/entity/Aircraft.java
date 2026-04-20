package org.global.airtransportation.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Check;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "aircrafts", schema = "bookings")
public class Aircraft {

    @Id
    @Column(name = "aircraft_code", nullable = false, columnDefinition = "char(3)")
    private String aircraftCode;

    @Column(name = "model", nullable = false, columnDefinition = "text")
    private String model;

    @Column(
            name = "range",
            nullable = false,
            check = {
            @CheckConstraint(name = "chk_range", constraint = "range > 0")}
    )
    private Integer range;


    @OneToMany(mappedBy = "aircraft")
    private List<Flight> flights;

    @OneToMany(mappedBy = "aircraft")
    private List<Seat> seats;

}
