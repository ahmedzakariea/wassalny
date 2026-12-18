
package com.example.uber.entity;

import jakarta.persistence.*;

@Entity
@Table(
        name = "declined_trips",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"trip_id", "driver_id"})
        }
)
public class DeclinedTrip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "trip_id", nullable = false)
    private Long tripId;

    @Column(name = "driver_id", nullable = false)
    private Long driverId;

    public DeclinedTrip() {}

    public DeclinedTrip(Long tripId, Long driverId) {
        this.tripId = tripId;
        this.driverId = driverId;
    }

    public Long getId() {
        return id;
    }

    public Long getTripId() {
        return tripId;
    }

    public void setTripId(Long tripId) {
        this.tripId = tripId;
    }

    public Long getDriverId() {
        return driverId;
    }

    public void setDriverId(Long driverId) {
        this.driverId = driverId;
    }
}
