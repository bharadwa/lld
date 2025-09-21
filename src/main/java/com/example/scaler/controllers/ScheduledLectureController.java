package com.example.scaler.controllers;

import com.example.scaler.dtos.RescheduleScheduledLectureRequestDto;
import com.example.scaler.dtos.RescheduleScheduledLectureResponseDto;
import com.example.scaler.dtos.ResponseStatus;
import com.example.scaler.exceptions.InvalidScheduledLectureException;
import com.example.scaler.services.ScheduledLectureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class ScheduledLectureController {


    private final ScheduledLectureService scheduledLectureService;


    @Autowired
    public ScheduledLectureController (ScheduledLectureService scheduledLectureService) {
        this.scheduledLectureService = scheduledLectureService;
    }
    public RescheduleScheduledLectureResponseDto rescheduleScheduledLecture(RescheduleScheduledLectureRequestDto requestDto) {

        RescheduleScheduledLectureResponseDto response = new RescheduleScheduledLectureResponseDto();

        try {
            response.setScheduledLectures(this.scheduledLectureService.rescheduleScheduledLecture(requestDto.getScheduledLectureId()));

            response.setResponseStatus(ResponseStatus.SUCCESS);
        } catch (InvalidScheduledLectureException e) {
            response.setResponseStatus(ResponseStatus.FAILURE);
        }
        return response;
    }
}
