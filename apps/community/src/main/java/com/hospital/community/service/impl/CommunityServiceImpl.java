package com.hospital.community.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hospital.community.entity.GuanyuwomenDO;
import com.hospital.community.entity.NewsDO;
import com.hospital.community.mapper.GuanyuwomenMapper;
import com.hospital.community.mapper.NewsMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommunityServiceImpl {

    private final GuanyuwomenMapper guanyuwomenMapper;
    private final NewsMapper newsMapper;

    // Guanyuwomen
    public List<GuanyuwomenDO> listHospital() {
        return guanyuwomenMapper.selectList(new LambdaQueryWrapper<GuanyuwomenDO>().orderByDesc(GuanyuwomenDO::getAddtime));
    }
    public GuanyuwomenDO getHospitalById(Long id) { return guanyuwomenMapper.selectById(id); }
    @Transactional
    public GuanyuwomenDO saveHospital(GuanyuwomenDO g) {
        if (g.getAddtime() == null) g.setAddtime(LocalDateTime.now());
        if (g.getId() == null) guanyuwomenMapper.insert(g); else guanyuwomenMapper.updateById(g);
        return g;
    }

    // News
    public List<NewsDO> listNews() {
        return newsMapper.selectList(new LambdaQueryWrapper<NewsDO>().orderByDesc(NewsDO::getAddtime));
    }
    public NewsDO getNewsById(Long id) { return newsMapper.selectById(id); }
    @Transactional
    public NewsDO saveNews(NewsDO n) {
        if (n.getAddtime() == null) n.setAddtime(LocalDateTime.now());
        if (n.getId() == null) newsMapper.insert(n); else newsMapper.updateById(n);
        return n;
    }
}
