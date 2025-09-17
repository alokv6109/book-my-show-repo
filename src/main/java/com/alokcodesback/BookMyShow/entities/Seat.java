package com.alokcodesback.BookMyShow.entities;

import com.alokcodesback.BookMyShow.entities.enums.AvailibilityStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "@type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = GoldSeat.class, name = "goldSeat"),
        @JsonSubTypes.Type(value = SilverSeat.class, name = "silverSeat")
})
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "seat_type", discriminatorType = DiscriminatorType.STRING)
@Data
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Enumerated(EnumType.STRING)
    private AvailibilityStatus availabilityStatus;

    private String seatNumber;

    @ManyToOne
    @JoinColumn(name = "screen_id", nullable = false)
    private Screen screen;

    @Version
    private int version;

    @OneToMany(mappedBy = "seat", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Audience> audiences= new ArrayList<>();
}
