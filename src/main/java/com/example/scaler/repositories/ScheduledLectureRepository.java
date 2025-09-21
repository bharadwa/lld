package com.example.scaler.repositories;

import com.example.scaler.models.Batch;
import com.example.scaler.models.ScheduledLecture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

import java.util.Date;

@Repository
public interface ScheduledLectureRepository extends JpaRepository<ScheduledLecture,Long> {

   public List<ScheduledLecture> findAllByBatchAndLectureStartTimeGreaterThanEqual(Batch batch, Date lectureStartTime);
}
