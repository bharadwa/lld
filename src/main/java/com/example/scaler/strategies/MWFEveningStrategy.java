package com.example.scaler.strategies;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.scaler.models.Batch;
import com.example.scaler.models.Instructor;
import com.example.scaler.models.Lecture;
import com.example.scaler.models.Schedule;
import com.example.scaler.models.ScheduledLecture;

@Component
public class MWFEveningStrategy implements ScheduleLectureStrategy{


    @Override
    public Schedule getScheduleType() {
        return Schedule.MWF_EVENING;
    }

    @Override
    public List<ScheduledLecture> getLectureSchedules(List<Lecture> lectures, Batch batch, Instructor instructor) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getLectureSchedules'");
    }
    
}
