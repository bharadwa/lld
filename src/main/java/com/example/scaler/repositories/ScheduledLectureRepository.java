package com.example.scaler.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.scaler.models.ScheduledLecture;

@Repository
public interface ScheduledLectureRepository extends JpaRepository<ScheduledLecture,Long>{

    @Query(nativeQuery = true,value = "SELECT * FROM scheduled_lecture WHERE batch_id = ?1 ORDER BY id DESC LIMIT 1")
    ScheduledLecture findLastScheduledLectureByBatchId(Long batchId);
}
