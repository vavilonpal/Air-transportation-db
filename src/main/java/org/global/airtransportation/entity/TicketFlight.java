package org.global.airtransportation.entity;

import jakarta.persistence.*;
import lombok.*;
import org.global.airtransportation.converter.FareConditionConverter;
import org.global.airtransportation.enums.FareCondition;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(
        name = "ticket_flights",
        schema = "bookings",
        check = {
                @CheckConstraint(name = "chk_amount", constraint = "amount >= 0"),
                @CheckConstraint(name = "chk_fare",
                        constraint = "fare_conditions IN ('Economy', 'Comfort', 'Business')")
        }
)
public class TicketFlight {

    @EmbeddedId
    private TicketFlightId id;

    @Convert(converter = FareConditionConverter.class)
    @Column(name = "fare_conditions", nullable = false, length = 10)
    private FareCondition fareConditions;

    @Column(name = "amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @MapsId("flightId")
    @ManyToOne(optional = false)
    @JoinColumn(name = "flight_id", nullable = false)
    private Flight flight;

    @MapsId("ticketNo")
    @ManyToOne(optional = false)
    @JoinColumn(name = "ticket_no", nullable = false, columnDefinition = "bpchar(13)")
    private Ticket ticket;

    @OneToMany(mappedBy = "ticketFlight")
    private java.util.List<BoardingPass> boardingPasses;

    @Embeddable
    @AllArgsConstructor
    @NoArgsConstructor
    @EqualsAndHashCode(of = {"ticketNo", "flightId"})
    public static class TicketFlightId implements Serializable {

        @Column(name = "ticket_no", columnDefinition = "bpchar(13)", nullable = false)
        private String ticketNo;

        @Column(name = "flight_id", nullable = false)
        private Integer flightId;
    }
}