package com.example.scaler.strategies;

import java.util.List;

import com.example.scaler.models.Batch;
import com.example.scaler.models.Instructor;
import com.example.scaler.models.Lecture;
import com.example.scaler.models.Schedule;
import com.example.scaler.models.ScheduledLecture;

public interface ScheduleLectureStrategy {

    Schedule getScheduleType();
    
    List<ScheduledLecture> getLectureSchedules(List<Lecture> lectures,Batch batch,Instructor instructor);
}

