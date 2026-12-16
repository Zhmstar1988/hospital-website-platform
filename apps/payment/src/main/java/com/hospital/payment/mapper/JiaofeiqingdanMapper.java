package com.hospital.payment.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hospital.payment.entity.JiaofeiqingdanDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface JiaofeiqingdanMapper extends BaseMapper<JiaofeiqingdanDO> {
    @Select("SELECT * FROM jiaofeiqingdan WHERE feiyongbianhao = #{bianhao}")
    JiaofeiqingdanDO findByBianhao(String bianhao);
}
