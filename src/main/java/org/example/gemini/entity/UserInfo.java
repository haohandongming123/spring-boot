package org.example.gemini.entity;

import lombok.Data;

@Data // 自动生成 getter, setter, toString, equals, hashCode 等方法
public class UserInfo {
    public enum Gender {
        MALE, FEMALE
    }

    private Integer uid;     // 改为 Integer 对应数据库自增主键
    private String name;
    private int age;         // 实验要求为 int
    private Gender gender;
    private String photoUrl; // 对应数据库 photo_url
    private String infoText; // 对应数据库 info_text
}