package com.alokcodesback.BookMyShow.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@DiscriminatorValue("SILVER")
@Data
public class SilverSeat extends Seat{

    private Double baseFare;

    private String description;
}
