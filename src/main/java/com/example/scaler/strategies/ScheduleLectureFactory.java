package com.example.scaler.strategies;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.scaler.models.Schedule;

@Component
public class ScheduleLectureFactory {


    private final Map<Schedule,ScheduleLectureStrategy> lecutureRegistry;

    @Autowired
    private ScheduleLectureFactory(MWFEveningStrategy mwfEveningStrategy,MWFMorningStrategy mwfMorningStrategy,TTSMorningStragegy ttsMorningStragegy,TTSEveningStrategy ttsEveningStrategy) {
        lecutureRegistry=new HashMap<>();
        lecutureRegistry.put(mwfEveningStrategy.getScheduleType(),mwfEveningStrategy);
        lecutureRegistry.put(mwfMorningStrategy.getScheduleType(),mwfMorningStrategy);
        lecutureRegistry.put(ttsMorningStragegy.getScheduleType(),ttsMorningStragegy);
        lecutureRegistry.put(ttsEveningStrategy.getScheduleType(),ttsEveningStrategy);
    }

    public ScheduleLectureStrategy getLectureStrategy(Schedule schedule) {
		ScheduleLectureStrategy strategy = lecutureRegistry.get(schedule);
		if (strategy == null) {
			throw new IllegalArgumentException("No strategy found for schedule type: " + schedule);
		}
		return strategy;
	}
    
}
