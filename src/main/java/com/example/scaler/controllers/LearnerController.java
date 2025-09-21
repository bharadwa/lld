package com.example.scaler.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.example.scaler.dtos.FetchTimelineRequestDto;
import com.example.scaler.dtos.FetchTimelineResponseDto;
import com.example.scaler.dtos.ResponseStatus;
import com.example.scaler.exceptions.InvalidLearnerException;
import com.example.scaler.services.LearnerService;

@Controller
public class LearnerController {

    private final LearnerService learnerService;


    @Autowired
    public LearnerController (LearnerService learnerService) {
         this.learnerService=learnerService;
    }


    public FetchTimelineResponseDto fetchTimeline(FetchTimelineRequestDto requestDto){
        FetchTimelineResponseDto response =new FetchTimelineResponseDto();

        try {
            response.setLectures(this.learnerService.fetchTimeline(requestDto.getLearnerId()));
            response.setResponseStatus(ResponseStatus.SUCCESS);
        } catch (InvalidLearnerException e) {
            response.setResponseStatus(ResponseStatus.FAILURE);
        }
        return response;
    }
}
