package com.cg.genai.hhccapplication.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.genai.hhccapplication.dto.ScheduleDto;
import com.cg.genai.hhccapplication.entity.Schedule;
import com.cg.genai.hhccapplication.entity.User;
import com.cg.genai.hhccapplication.repository.FamilyMemberRepository;
import com.cg.genai.hhccapplication.repository.PetRepository;
import com.cg.genai.hhccapplication.repository.ScheduleRepository;

@Service
public class ScheduleService {
    @Autowired
    private ScheduleRepository scheduleRepository;
    
    @Autowired
    private UserService userService;
    @Autowired
    private PetRepository petRepository;
    @Autowired
    private FamilyMemberRepository familyRepository;

    public ScheduleDto createSchedule(ScheduleDto scheduleDto,String username) {
		Schedule schedule = convertToEntity(scheduleDto,username);
		schedule= scheduleRepository.save(schedule);
		scheduleDto.setId(schedule.getId());
		return scheduleDto;
    }

    public List<ScheduleDto> getSchedulesByUserId(String username) {
        return scheduleRepository.findByUser(username).stream()
				.map(this::convertToDto)
				.toList();
    }
    
    public ScheduleDto getSchedulesByScheduleId(UUID scheduleId) {
        Schedule schedule= scheduleRepository.findById(scheduleId).orElseThrow(() -> new RuntimeException("Schedule not found with id: " + scheduleId));
        	return convertToDto(schedule);	
    }

   

    public void deleteSchedule(UUID id) {
        scheduleRepository.deleteById(id);
    }
    
    private ScheduleDto convertToDto(Schedule schedule) {
		ScheduleDto dto = new ScheduleDto();
		dto.setId(schedule.getId());
		dto.setScheduleType(schedule.getScheduleType());
		dto.setEntityId(schedule.getEntityId());
		dto.setPickupTime(schedule.getPickupTime());
		dto.setDropoffTime(schedule.getDropoffTime());
		dto.setPickupAddress(schedule.getPickupAddress());
		dto.setDropoffAddress(schedule.getDropoffAddress());
		dto.setAmount(schedule.getAmount());
		dto.setCreatedAt(schedule.getCreatedAt());
		if(schedule.getScheduleType().equalsIgnoreCase("pet")) {
			petRepository.findById(schedule.getEntityId())
				.ifPresent(pet -> dto.setEntityName(pet.getName()));
		}else if(schedule.getScheduleType().equalsIgnoreCase("family")) {
			familyRepository.findById(schedule.getEntityId())
				.ifPresent(familyMember -> dto.setEntityName(familyMember.getFirstName()+" "+familyMember.getLastName()));
		}
			
		return dto;
	}
    private Schedule convertToEntity(ScheduleDto dto, String username) {
    	User user = userService.findByUsername(username);
		Schedule schedule = new Schedule();
		if (dto.getId() != null) 
			schedule.setId(dto.getId()); 
		schedule.setScheduleType(dto.getScheduleType());
		schedule.setEntityId(dto.getEntityId());
		schedule.setPickupTime(dto.getPickupTime());
		schedule.setDropoffTime(dto.getDropoffTime());
		schedule.setPickupAddress(dto.getPickupAddress());
		schedule.setDropoffAddress(dto.getDropoffAddress());
		schedule.setAmount(dto.getAmount());
		schedule.setUser(user);
		schedule.setCreatedAt(LocalDateTime.now());
		return schedule;
	}
}
