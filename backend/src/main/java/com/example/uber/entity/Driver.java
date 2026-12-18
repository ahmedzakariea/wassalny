package com.example.uber.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "drivers")
public class Driver {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id" , nullable = false , unique = true)
    private Long userId;

    @Column(nullable = false)
    private boolean available;

    public Driver(){

    }

    public Long getId(){
        return id;
    }

    public void setId(Long Id){
        this.id=id;
    }

    public Long getUserId(){
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
