package com.example.scaler.models;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Setter
@Getter
public class ScheduledLecture extends BaseModel{

    @ManyToOne
    private Lecture lecture;
    @ManyToOne(fetch = FetchType.EAGER)
    private Batch batch;

    @ManyToOne
    private Instructor instructor;
    private Date lectureStartTime;
    private Date lectureEndTime;
    private String lectureLink;
}
