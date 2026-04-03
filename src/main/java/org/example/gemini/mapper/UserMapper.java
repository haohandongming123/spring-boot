package org.example.gemini.mapper;

import org.apache.ibatis.annotations.*;
import org.example.gemini.entity.UserInfo;

@Mapper
public interface UserMapper {

    // 插入数据。使用 @Options 获取自增的主键，并自动回填到 userInfo 对象的 uid 属性中
    @Insert("INSERT INTO user_info(name, age, gender, photo_url, info_text) " +
            "VALUES(#{name}, #{age}, #{gender}, #{photoUrl}, #{infoText})")
    @Options(useGeneratedKeys = true, keyProperty = "uid")
    int insertUser(UserInfo userInfo);

    // 查询数据（由于数据库的主键是 INT，所以参数类型改为 Integer）
    @Select("SELECT * FROM user_info WHERE uid = #{uid}")
    UserInfo selectUser(Integer uid);

    // 更新数据
    @Update("UPDATE user_info SET name=#{name}, age=#{age}, gender=#{gender}, " +
            "photo_url=#{photoUrl}, info_text=#{infoText} WHERE uid=#{uid}")
    int updateUser(UserInfo userInfo);

    // 删除数据（为保证原有Controller功能完整，额外补充删除方法）
    @Delete("DELETE FROM user_info WHERE uid = #{uid}")
    int deleteUser(Integer uid);
}