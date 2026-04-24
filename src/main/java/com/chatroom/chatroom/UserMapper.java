package com.chatroom.chatroom;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Mapper;

@Mapper // 必须加这个！
public interface UserMapper {

    @Insert("INSERT INTO user(username,password,nickname) VALUES(#{username},#{password},#{nickname})")
    int register(User user);

    @Select("SELECT * FROM user WHERE username=#{username} AND password=#{password}")
    User login(@Param("username") String username, @Param("password") String password);
}