package com.example.scaler.dtos;

import com.example.scaler.models.ScheduledLecture;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class FetchTimelineResponseDto {

    private List<ScheduledLecture> lectures;
    private ResponseStatus responseStatus;
}
