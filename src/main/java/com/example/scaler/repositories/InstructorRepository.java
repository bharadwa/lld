package com.example.scaler.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.scaler.models.Instructor;

@Repository
public interface InstructorRepository extends JpaRepository<Instructor,Long>{
}
