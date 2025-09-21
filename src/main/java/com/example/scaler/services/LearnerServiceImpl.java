package com.example.scaler.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.scaler.exceptions.InvalidLearnerException;
import com.example.scaler.models.BatchLearner;
import com.example.scaler.models.Learner;
import com.example.scaler.models.ScheduledLecture;
import com.example.scaler.repositories.BatchLearnerRepository;
import com.example.scaler.repositories.BatchRepository;
import com.example.scaler.repositories.LearnerRepository;
import com.example.scaler.repositories.LectureRepository;
import com.example.scaler.repositories.ScheduledLectureRepository;

@Service
public class LearnerServiceImpl implements LearnerService {

    private final BatchLearnerRepository batchLearnerRepository;

    private final BatchRepository batchRepository;

    private final LearnerRepository learnerRepository;

    private final LectureRepository lectureRepository;

    private final ScheduledLectureRepository scheduledLectureRepository;



    @Autowired
    public LearnerServiceImpl (BatchLearnerRepository batchLearnerRepository,BatchRepository batchRepository,LearnerRepository learnerRepository,
    LectureRepository lectureRepository,ScheduledLectureRepository scheduledLectureRepository) {
              this.batchLearnerRepository=batchLearnerRepository;
              this.batchRepository=batchRepository;
              this.learnerRepository=learnerRepository;
              this.lectureRepository=lectureRepository;
              this.scheduledLectureRepository=scheduledLectureRepository;
    }
    @Override
    public List<ScheduledLecture> fetchTimeline(long learnerId) throws InvalidLearnerException {
        
      Learner learner=this.learnerRepository.findById(learnerId).orElseThrow( () -> new InvalidLearnerException("Invalid Learner Exception"));

      List<BatchLearner>  batchLeaners=this.batchLearnerRepository.findAllByLearner(learner);
      List<ScheduledLecture> sheculedLecutes=new ArrayList<>();

      batchLeaners.forEach(bl -> {
          if(bl.getExitDate()==null) {
            sheculedLecutes.addAll(scheduledLectureRepository.findAllByLectureStartTimeGreaterThanEqualAndBatch(bl.getEntryDate(), bl.getBatch()));
          }else {
            sheculedLecutes.addAll(scheduledLectureRepository.findAllByLectureStartTimeGreaterThanEqualAndLectureEndTimeLessThanEqualAndBatch(bl.getEntryDate(), bl.getExitDate(), bl.getBatch()));
          }
      });
      return sheculedLecutes;
      
    }
    
}
