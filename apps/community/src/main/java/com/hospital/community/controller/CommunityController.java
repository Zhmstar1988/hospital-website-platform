package com.hospital.community.controller;
import com.hospital.common.core.result.Result;
import com.hospital.community.entity.GuanyuwomenDO;
import com.hospital.community.entity.NewsDO;
import com.hospital.community.service.impl.CommunityServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/community")
@RequiredArgsConstructor
public class CommunityController {
    private final CommunityServiceImpl communityService;

    @GetMapping("/guanyuwomen/list")
    public Result<List<GuanyuwomenDO>> listHospital() { return Result.success(communityService.listHospital()); }
    @GetMapping("/guanyuwomen/{id}")
    public Result<GuanyuwomenDO> getHospital(@PathVariable Long id) { return Result.success(communityService.getHospitalById(id)); }
    @PostMapping("/guanyuwomen")
    public Result<GuanyuwomenDO> saveHospital(@RequestBody GuanyuwomenDO g) { return Result.success(communityService.saveHospital(g)); }

    @GetMapping("/news/list")
    public Result<List<NewsDO>> listNews() { return Result.success(communityService.listNews()); }
    @GetMapping("/news/{id}")
    public Result<NewsDO> getNews(@PathVariable Long id) { return Result.success(communityService.getNewsById(id)); }
    @PostMapping("/news")
    public Result<NewsDO> saveNews(@RequestBody NewsDO n) { return Result.success(communityService.saveNews(n)); }
}
