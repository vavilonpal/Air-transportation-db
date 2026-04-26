package org.global.airtransportation.entity;

import jakarta.persistence.*;
import lombok.*;
import org.global.airtransportation.converter.FareConditionConverter;
import org.global.airtransportation.enums.FareCondition;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.io.Serializable;

@Getter
@Setter
@Entity
@Table(
        name = "seats",
        schema = "bookings",
        check = @CheckConstraint(name = "chk_fare_conditions",
                constraint = "fare_conditions IN ('Economy', 'Comfort', 'Business')")
)
public class Seat {

    @EmbeddedId
    private SeatId id;

    @Convert(converter = FareConditionConverter.class)
    @Column(name = "fare_conditions", nullable = false, length = 10)
    private FareCondition fareConditions;

    @MapsId("aircraftCode")
    @ManyToOne(optional = false)
    @JoinColumn(name = "aircraft_code", columnDefinition = "bpchar(3)")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Aircraft aircraft;




    @Embeddable
    @AllArgsConstructor
    @NoArgsConstructor
    @EqualsAndHashCode(of = {"aircraftCode", "seatNo"})
    public static class SeatId implements Serializable {
        @Column(name = "aircraft_code", nullable = false, columnDefinition = "bpchar(3)")
        private String aircraftCode;

        @Column(name = "seat_no", nullable = false, length = 4)
        private String seatNo;
    }


}