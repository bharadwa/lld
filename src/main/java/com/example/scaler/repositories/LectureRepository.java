package com.example.scaler.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.scaler.models.Lecture;

@Repository
public interface LectureRepository extends JpaRepository<Lecture,Long>{

}
