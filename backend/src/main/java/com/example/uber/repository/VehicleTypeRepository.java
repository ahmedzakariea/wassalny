package com.example.uber.repository;
import com.example.uber.entity.VehicleType;
import org.springframework.data.jpa.repository.JpaRepository;
public interface VehicleTypeRepository extends JpaRepository<VehicleType , Long> {
}
