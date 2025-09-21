package lk.ijse.gdse72.back_end.service;

import lk.ijse.gdse72.back_end.dto.ScheduleDto;
import lk.ijse.gdse72.back_end.entity.Schedule;
import lk.ijse.gdse72.back_end.entity.User;
import lk.ijse.gdse72.back_end.repository.ScheduleRepository;
import lk.ijse.gdse72.back_end.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ScheduleService {
    @Autowired
    ScheduleRepository scheduleRepository;
    @Autowired
    UserRepository userRepository;
    public String save(ScheduleDto scheduleDto) {
        scheduleRepository.save(new Schedule(
                userRepository.findByEmailsid(scheduleDto.getUser()),
                scheduleDto.getAddress(),
                scheduleDto.getDate(),
                scheduleDto.getTime(),
                scheduleDto.getPhone(),
                scheduleDto.getType(),
                scheduleDto.getNote()
        ));
        return "Save Successfully";
    }

    public List<ScheduleDto> retreive() {
        List<Schedule> data = scheduleRepository.findAll();
        List<ScheduleDto> newData = new ArrayList<>();
        for (Schedule schedule: data){
            newData.add(
                    new ScheduleDto(
                            schedule.getId(),
                            schedule.getUser().getAddress(),
                            schedule.getDate(),
                            schedule.getAddress(),
                            schedule.getTime(),
                            schedule.getType(),
                            schedule.getPhone(),
                            schedule.getNote(),
                            schedule.getAsignUser() !=null ? schedule.getAsignUser().getEmail():null
                    )
            );
        }
        return  newData;
    }

    public String deleteSchedule(String id) {
        Schedule schedule = scheduleRepository.findByIds(id);
        scheduleRepository.delete(schedule);
        return "Schedule Registration Successful";
    }

    public String updateSchedule(ScheduleDto scheduleDto) {
        Schedule schedule = scheduleRepository.findByIds(scheduleDto.getId().toString());
        schedule.setAddress(scheduleDto.getAddress());
        schedule.setDate(scheduleDto.getDate());
        schedule.setTime(scheduleDto.getTime());
        schedule.setNote(scheduleDto.getNote());
        schedule.setPhone(scheduleDto.getPhone());
        schedule.setType(scheduleDto.getType());
        scheduleRepository.save(schedule);
        return "Schedule Registration Successful";
    }

    public List<ScheduleDto> getByEmployee(String id) {
        try{
            System.out.println("getByEmployee :"+id);
            User user = userRepository.findByEmails(id);
            System.out.println("getByEmployee : "+user);
            List<Schedule> data;
            if(user!=null) {
                data = scheduleRepository.findByUser(user);
            }else{
                return null;
            }
            List<ScheduleDto> newData = new ArrayList<>();
            System.out.println("data: " + data);
            for (Schedule schedule : data) {
                newData.add(
                        new ScheduleDto(
                                schedule.getUser().getAddress(),
                                schedule.getDate(),
                                schedule.getAddress(),
                                schedule.getTime(),
                                schedule.getType(),
                                schedule.getPhone(),
                                schedule.getNote()
                        )
                );
            }
            System.out.println("data: " + newData);
            return newData;
        }catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }

    public String setEmployeeSchedule(String id, String emp) {
        try{
            System.out.println(emp);
            User user = userRepository.findByEmails(emp);
            Schedule schedule = scheduleRepository.findByIds(id);
            schedule.setAsignUser(user);
            scheduleRepository.save(schedule);
            return "Successfully saved";
        }catch(Exception e){
            e.printStackTrace();
        }
        return "failed to save";
    }
}
