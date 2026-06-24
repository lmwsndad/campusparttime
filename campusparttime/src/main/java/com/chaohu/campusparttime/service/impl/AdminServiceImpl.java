package com.chaohu.campusparttime.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.entity.Admin;
import com.chaohu.campusparttime.entity.Company;
import com.chaohu.campusparttime.entity.MessageBoard;
import com.chaohu.campusparttime.entity.Student;
import com.chaohu.campusparttime.exception.BusinessException;
import com.chaohu.campusparttime.mapper.AdminMapper;
import com.chaohu.campusparttime.mapper.CompanyMapper;
import com.chaohu.campusparttime.mapper.MessageBoardMapper;
import com.chaohu.campusparttime.mapper.StudentMapper;
import com.chaohu.campusparttime.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminMapper adminMapper;

    @Autowired
    private StudentMapper studentMapper;

    @Autowired
    private CompanyMapper companyMapper;

    @Autowired
    private MessageBoardMapper messageBoardMapper;

    @Override
    public Admin getAdminById(Long id) {
        return adminMapper.findselectById(id);
    }

    @Override
    public List<Admin> getAllAdmins() {
        return adminMapper.selectList(null);
    }

    @Override
    public boolean saveOrUpdateAdmin(Admin admin) {
        if (admin.getId() == null) {
            return adminMapper.insert(admin) > 0;
        } else {
            return adminMapper.updateById(admin) > 0;
        }
    }

    @Override
    public boolean deleteAdmin(Long id) {
        return adminMapper.deleteById(id) > 0;
    }

    @Override
    public Admin login(String username, String password) {
        QueryWrapper<Admin> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username)
                .eq("password", password);
        return adminMapper.selectOne(queryWrapper);
    }


}