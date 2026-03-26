package org.example.gemini.controller;

import org.example.gemini.entity.Gender;
import org.example.gemini.entity.User;
import org.example.gemini.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/search")
    public User search(@RequestParam("uid") String uid) {
        return userService.getUser(uid);
    }

    @PostMapping("/add")
    public String add(
            @RequestParam("name") String name,
            @RequestParam("age") Integer age,
            @RequestParam("gender") String gender,
            @RequestParam(value = "intro", required = false) String intro,
            @RequestParam(value = "file", required = false) MultipartFile file) {
        try {
            User user = new User();
            user.setName(name);
            user.setAge(age);
            user.setGender(Gender.valueOf(gender));
            user.setIntro(intro);

            User savedUser = userService.addUser(user, file);
            return "添加成功! 您的 UID 是: " + savedUser.getUid();
        } catch (Exception e) {
            e.printStackTrace();
            return "添加失败: " + e.getMessage();
        }
    }

    @DeleteMapping("/delete")
    public String delete(@RequestParam("uid") String uid) {
        boolean isDeleted = userService.deleteUserById(uid);
        if (isDeleted) {
            return "删除成功";
        } else {
            return "删除失败，未找到该用户";
        }
    }
}