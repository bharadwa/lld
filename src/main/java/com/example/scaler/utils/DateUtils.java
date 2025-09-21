package com.example.scaler.utils;

import com.example.scaler.models.Schedule;
import org.springframework.data.util.Pair;

import java.util.*;

public class DateUtils {


    public static List<Pair<Date, Date>>  rescheduledLectures(Date lastBateDate , Schedule scheduleType , int numOfLectures)  {
        List<Pair<Date,Date>> rescheduleDatesList = new ArrayList<>();
        int count=0;
        Date firstDate = getFirstDateByLastDateAndScheduleType(lastBateDate, scheduleType);
        Date secondDate= (Date) firstDate.clone();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(secondDate);
        calendar.add(Calendar.HOUR_OF_DAY, 2);
        calendar.add(Calendar.MINUTE, 30);
        rescheduleDatesList.add(Pair.of(firstDate,calendar.getTime()));
        count++;
        lastBateDate =firstDate;
        while(count<=numOfLectures){
            firstDate =getFirstDateByLastDateAndScheduleType(lastBateDate,scheduleType);
            secondDate= (Date) firstDate.clone();
            calendar.setTime(secondDate);
            calendar.add(Calendar.HOUR_OF_DAY, 2);
            calendar.add(Calendar.MINUTE, 30);
            rescheduleDatesList.add(Pair.of(firstDate,calendar.getTime()));
            lastBateDate=firstDate;
            count++;

        }
        return rescheduleDatesList;

    }

    private static boolean isMWF(Schedule schedule) {
        return Arrays.asList(Schedule.MWF_MORNING,Schedule.MWF_EVENING).contains(schedule);
    }

    private static boolean isTTS(Schedule schedule) {
        return Arrays.asList(Schedule.TTS_EVENING,Schedule.TTS_EVENING).contains(schedule);
    }

    private static Date getFirstDateByLastDateAndScheduleType(Date lastDate,Schedule schedule) {

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(lastDate);
        int dayNum=calendar.get(Calendar.DAY_OF_WEEK);
        if(isMWF(schedule)) {
            if(dayNum==Calendar.MONDAY || dayNum==Calendar.WEDNESDAY || dayNum==Calendar.SATURDAY){
                calendar.add(Calendar.DATE,2);
            }else if(dayNum==Calendar.THURSDAY||dayNum==Calendar.TUESDAY||dayNum==Calendar.SUNDAY){
                calendar.add(Calendar.DATE,1);
            }else {
                //for firday we will wait 3 days
                calendar.add(Calendar.DATE,3);
            }
        }else if(isTTS(schedule)){
            if(dayNum==Calendar.MONDAY || dayNum==Calendar.WEDNESDAY || dayNum==Calendar.FRIDAY){
                calendar.add(Calendar.DATE,1);
            }else if(dayNum==Calendar.THURSDAY||dayNum==Calendar.TUESDAY||dayNum==Calendar.SUNDAY){
                calendar.add(Calendar.DATE,2);
            }else {
                //for saturday we wait 3 days
                calendar.add(Calendar.DATE,3);
            }
        }

        return calendar.getTime();
    }

}
