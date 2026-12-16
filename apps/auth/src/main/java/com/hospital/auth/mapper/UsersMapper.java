package com.hospital.auth.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hospital.auth.entity.UsersDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UsersMapper extends BaseMapper<UsersDO> {
    @Select("SELECT * FROM users WHERE username = #{username}")
    UsersDO findByUsername(String username);
}
