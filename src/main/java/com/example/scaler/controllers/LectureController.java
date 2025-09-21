package com.example.scaler.controllers;

import org.springframework.stereotype.Controller;

import com.example.scaler.dtos.ResponseStatus;
import com.example.scaler.dtos.ScheduleLectureRequestDto;
import com.example.scaler.dtos.ScheduleLecturesResponseDto;
import com.example.scaler.exceptions.InvalidBatchException;
import com.example.scaler.exceptions.InvalidInstructorException;
import com.example.scaler.exceptions.InvalidLectureException;
import com.example.scaler.services.LectureService;

@Controller
public class LectureController {

    private final LectureService lectureService;

    public LectureController(LectureService lectureService) {
        this.lectureService=lectureService;
    }

    public ScheduleLecturesResponseDto scheduleLectures(ScheduleLectureRequestDto requestDto) {
        ScheduleLecturesResponseDto response =new ScheduleLecturesResponseDto();
        try {
            response.setScheduledLectures(this.lectureService.scheduleLectures(requestDto.getLectureIds(), requestDto.getInstructorId(), requestDto.getBatchId()));
            response.setResponseStatus(ResponseStatus.SUCCESS);
        } catch (InvalidLectureException | InvalidInstructorException | InvalidBatchException e) {
           response.setResponseStatus(ResponseStatus.FAILURE);
        }
        return response;
    }
}
