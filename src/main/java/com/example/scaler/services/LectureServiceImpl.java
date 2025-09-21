package com.example.scaler.services;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.data.util.Pair;
import org.springframework.stereotype.Service;

import com.example.scaler.exceptions.InvalidBatchException;
import com.example.scaler.exceptions.InvalidInstructorException;
import com.example.scaler.exceptions.InvalidLectureException;
import com.example.scaler.models.Batch;
import com.example.scaler.models.Instructor;
import com.example.scaler.models.Lecture;
import com.example.scaler.models.ScheduledLecture;
import com.example.scaler.repositories.BatchRepository;
import com.example.scaler.repositories.InstructorRepository;
import com.example.scaler.repositories.LectureRepository;
import com.example.scaler.repositories.ScheduledLectureRepository;
import com.example.scaler.strategies.ScheduleLectureFactory;
import com.example.scaler.utils.DateUtils;
import com.example.scaler.utils.DronaUtils;

@Service
public class LectureServiceImpl implements LectureService{

    private final BatchRepository batchRepository;

    private final InstructorRepository instructorRepository;

    private final LectureRepository lectureRepository;

    private final ScheduledLectureRepository scheduleLectureRepository;

    private final ScheduleLectureFactory scheduleLectureFactory;

    public LectureServiceImpl(BatchRepository batchRepository, InstructorRepository instructorRepository,
        LectureRepository lectureRepository, ScheduledLectureRepository scheduledLectureRepository,
        ScheduleLectureFactory scheduleLectureFactory)  {
            this.batchRepository=batchRepository;
            this.instructorRepository=instructorRepository;
            this.lectureRepository=lectureRepository;
            this.scheduleLectureRepository=scheduledLectureRepository;
            this.scheduleLectureFactory=scheduleLectureFactory;
        }

    @Override
    public List<ScheduledLecture> scheduleLectures(List<Long> lectureIds, Long instructorId, Long batchId)
            throws InvalidLectureException, InvalidInstructorException, InvalidBatchException {
          Batch batch= this.batchRepository.findById(batchId).orElseThrow( () -> new InvalidBatchException("Batch not found"));
          Instructor instructor=this.instructorRepository.findById(instructorId).orElseThrow( () -> new InvalidInstructorException("Instructor not found"));
          List<Lecture> lectures=this.lectureRepository.findAllById(lectureIds);    
          if(lectures.size()!=lectureIds.size()) {
              throw new InvalidLectureException("Some lectures not found");
          }

          ScheduledLecture lastLecture=this.scheduleLectureRepository.findLastScheduledLectureByBatchId(batch.getId());
          List<Pair<Date,Date>> dates=DateUtils.generateDatesAsPerScheduleFromLastDate(lastLecture.getLectureEndTime(), batch.getSchedule(), lectures.size());

          List<ScheduledLecture> scheduleLectures=new ArrayList<>();
          for(int i=0;i<lectures.size();i++) {
            ScheduledLecture sc=new ScheduledLecture();
            sc.setBatch(batch);
            sc.setInstructor(instructor);
            sc.setLecture(lectures.get(i));
            sc.setLectureStartTime(dates.get(i).getFirst());
            sc.setLectureEndTime(dates.get(i).getSecond());
            sc.setLectureLink(DronaUtils.generateUniqueLectureLink());
            scheduleLectures.add(sc);
          }
          return this.scheduleLectureRepository.saveAll(scheduleLectures);  
    }
    
}
