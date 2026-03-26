package org.example.gemini.entity;

public class User {
    private String uid;     // 用户唯一标识符，系统自动生成
    private String name;    // 用户姓名
    private Integer age;    // 用户年龄
    private Gender gender;  // 用户性别
    private String photo;   // 用户头像图片路径
    private String intro;   // 用户简介

    // 无参构造器
    public User() {
    }

    // 全参构造器（可选）
    public User(String uid, String name, Integer age, Gender gender, String photo, String intro) {
        this.uid = uid;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.photo = photo;
        this.intro = intro;
    }

    // Getter 方法
    public String getUid() {
        return uid;
    }

    public String getName() {
        return name;
    }

    public Integer getAge() {
        return age;
    }

    public Gender getGender() {
        return gender;
    }

    public String getPhoto() {
        return photo;
    }

    public String getIntro() {
        return intro;
    }

    // Setter 方法
    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public void setIntro(String intro) {
        this.intro = intro;
    }

    @Override
    public String toString() {
        return "User{" +
                "uid='" + uid + '\'' +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", gender=" + gender +
                ", photo='" + photo + '\'' +
                ", intro='" + intro + '\'' +
                '}';
    }
}