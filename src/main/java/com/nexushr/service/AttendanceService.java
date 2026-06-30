package com.nexushr.service;

import com.nexushr.entity.Attendance;
import com.nexushr.repository.AttendanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;

    public AttendanceService(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }

    public List<Attendance> getAllAttendance() {
        return attendanceRepository.findAll();
    }

    public Attendance saveAttendance(Attendance attendance) {
        return attendanceRepository.save(attendance);
    }

    public void deleteAttendance(Long id) {
        attendanceRepository.deleteById(id);
    }

    public List<Attendance> getAttendanceReport() {
        return attendanceRepository.findAll();
    }

    public long countByStatus(String status) {
        return attendanceRepository.findAll()
                .stream()
                .filter(a -> status.equalsIgnoreCase(a.getStatus()))
                .count();
    }
}