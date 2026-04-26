package org.global.airtransportation.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.global.airtransportation.enums.FlightStatus;
import org.hibernate.annotations.Check;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "flights",
        schema = "bookings",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_flight_no_date",
                        columnNames = {"flight_no", "scheduled_departure"}
                )
        }
)
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "flight_id", nullable = false)
    private Integer id;

    @Column(name = "flight_no", nullable = false, columnDefinition = "bpchar(6)")
    private String flightNo;

    @Column(name = "scheduled_departure", nullable = false)
    private OffsetDateTime scheduledDeparture;

    @Column(name = "scheduled_arrival", nullable = false,
            check = {
                    @CheckConstraint(constraint = "scheduled_arrival > scheduled_departure")
            }
    )
    private OffsetDateTime  scheduledArrival;

    @Column(name = "status", nullable = false,
            check = {
                    @CheckConstraint(constraint = "status IN ('On Time','Delayed','Departed','Arrived','Scheduled','Cancelled')")
            }
    )
    @Enumerated(EnumType.STRING)
    private FlightStatus status;

    @ManyToOne(optional = false)
    @JoinColumn(name = "departure_airport", nullable = false)
    private Airport departureAirport;

    @ManyToOne(optional = false)
    @JoinColumn(name = "arrival_airport", nullable = false)
    private Airport arrivalAirport;

    @ManyToOne(optional = false)
    @JoinColumn(name = "aircraft_code", nullable = false)
    private Aircraft aircraft;

    @Column(name = "actual_departure")
    private OffsetDateTime  actualDeparture;

    @Column(name = "actual_arrival",
            check = {
                    @CheckConstraint(constraint = "(actual_arrival IS NULL) OR " +
                            "((actual_departure IS NOT NULL AND actual_arrival IS NOT NULL) AND (actual_arrival > actual_departure))")
            }
    )
    private OffsetDateTime  actualArrival;

    @OneToMany(mappedBy = "flight")
    private List<TicketFlight> ticketFlights;

}
