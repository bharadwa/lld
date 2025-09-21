package com.example.scaler.repositories;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.scaler.models.*;


@Repository
public interface ScheduledLectureRepository extends JpaRepository<ScheduledLecture,Long>{
    List<ScheduledLecture> findAllByLectureStartTimeGreaterThanEqualAndLectureEndTimeLessThanEqualAndBatch(Date lectureStartTime,Date lectureEndTime,Batch batch );

    List<ScheduledLecture> findAllByLectureStartTimeGreaterThanEqualAndBatch(Date lectureStartTime,Batch batch );


}
