package com.alokcodesback.BookMyShow.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@DiscriminatorValue("GOLD")
@Data
public class GoldSeat extends Seat{

    private Double baseFare;

    private String description;
}
