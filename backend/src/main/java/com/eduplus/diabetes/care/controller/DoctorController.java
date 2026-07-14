package com.eduplus.diabetes.care.controller;

import com.eduplus.diabetes.care.common.result.Result;
import com.eduplus.diabetes.care.entity.AiDoctor;
import com.eduplus.diabetes.care.service.DoctorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * AI 医师 Controller
 */
@Slf4j
@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    /**
     * 获取医师列表
     * GET /api/doctors
     */
    @GetMapping
    public Result<List<AiDoctor>> listDoctors() {
        List<AiDoctor> doctors = doctorService.getActiveDoctors();
        return Result.success(doctors);
    }

    /**
     * 获取医师详情
     * GET /api/doctors/{id}
     */
    @GetMapping("/{id}")
    public Result<AiDoctor> getDoctor(@PathVariable Long id) {
        AiDoctor doctor = doctorService.getDoctorById(id);
        return Result.success(doctor);
    }
}
