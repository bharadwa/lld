package com.example.scaler.services;

import com.example.scaler.exceptions.InvalidScheduledLectureException;
import com.example.scaler.models.ScheduledLecture;
import com.example.scaler.repositories.BatchRepository;
import com.example.scaler.repositories.LectureRepository;
import com.example.scaler.repositories.ScheduledLectureRepository;
import com.example.scaler.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Pair;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class ScheduledLectureServiceImpl implements ScheduledLectureService {

    private final ScheduledLectureRepository scheduledLectureRepository;

    private final LectureRepository lectureRepository;

    private final BatchRepository batchRepository;

    @Autowired
    public ScheduledLectureServiceImpl(ScheduledLectureRepository scheduledLectureRepository,
                                       LectureRepository lectureRepository,BatchRepository batchRepository) {
        this.batchRepository = batchRepository;
        this.scheduledLectureRepository = scheduledLectureRepository;
        this.lectureRepository = lectureRepository;
    }

    @Override
    public List<ScheduledLecture> rescheduleScheduledLecture(long scheduledLectureId) throws InvalidScheduledLectureException {
        ScheduledLecture lecture =this.scheduledLectureRepository.findById(scheduledLectureId).orElseThrow( () -> new InvalidScheduledLectureException("Invalid Schedule Lecture Exception"));
        List<ScheduledLecture> rescheduledLectures=scheduledLectureRepository.findAllByBatchAndLectureStartTimeGreaterThanEqual(lecture.getBatch(),lecture.getLectureStartTime());
        List<Pair<Date,Date>> resheduleDatesList= DateUtils.rescheduledLectures(lecture.getLectureStartTime(),lecture.getBatch().getSchedule(),rescheduledLectures.size());
        AtomicInteger counter= new AtomicInteger();
        rescheduledLectures.forEach( lect -> {
            lect.setLectureStartTime(resheduleDatesList.get(counter.get()).getFirst());
            lect.setLectureStartTime(resheduleDatesList.get(counter.get()).getSecond());
            counter.getAndIncrement();
        });
        return this.scheduledLectureRepository.saveAllAndFlush(rescheduledLectures);
    }
}
