package org.global.airtransportation.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(
        name = "boarding_passes",
        schema = "bookings",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_flight_boarding", columnNames = {"flight_id", "boarding_no"}),
                @UniqueConstraint(name = "uk_flight_seat", columnNames = {"flight_id", "seat_no"})
        }
)
public class BoardingPass {
    @EmbeddedId
    private BoardingPassId id;

    @Column(name = "boarding_no", nullable = false)
    private Integer boardingNo;

    @Column(name = "seat_no", nullable = false, length = 4)
    private String seatNo;

    @ManyToOne
    @JoinColumns({
            @JoinColumn(name = "ticket_no", referencedColumnName = "ticket_no", insertable = false, updatable = false),
            @JoinColumn(name = "flight_id", referencedColumnName = "flight_id", insertable = false, updatable = false)
    })
    private TicketFlight ticketFlight;




    @Embeddable
    @AllArgsConstructor
    @NoArgsConstructor
    @EqualsAndHashCode(of = {"ticketNo", "flightId"})
    public static class BoardingPassId implements Serializable{
        @Column(name = "ticket_no", columnDefinition = "char(13)", nullable = false)
        private String ticketNo;

        @Column(name = "flight_id", nullable = false)
        private Integer flightId;
    }
}
