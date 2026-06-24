package com.chaohu.campusparttime.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public interface ResetPasswordService {

    @Transactional
    boolean resetStudentPassword(Long studentId);


    @Transactional
    boolean resetConpanyPassword(Long companyId);
}