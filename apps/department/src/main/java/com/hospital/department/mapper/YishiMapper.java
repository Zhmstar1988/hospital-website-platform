package com.hospital.department.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hospital.department.entity.YishiDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface YishiMapper extends BaseMapper<YishiDO> {
    @Select("SELECT * FROM yishi WHERE yishigonghao = #{gonghao}")
    YishiDO findByGonghao(@Param("gonghao") String gonghao);
}
