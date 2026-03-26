package org.example.gemini.service;

import org.example.gemini.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class UserService {

    // 使用 Map 存储用户数据 (ConcurrentHashMap 保证线程安全)
    private Map<String, User> userMap = new ConcurrentHashMap<>();

    @Autowired
    private FileUploader fileUploader;

    // 添加用户 (包含头像上传逻辑)
    public User addUser(User user, MultipartFile file) throws IOException {
        // 自动生成唯一 uid (去掉横杠)
        String uid = UUID.randomUUID().toString().replace("-", "");
        user.setUid(uid);

        // 处理文件上传
        if (file != null && !file.isEmpty()) {
            String photoPath = fileUploader.uploadImg(file, uid);
            user.setPhoto(photoPath); // 设置头像路径
        }

        // 存入 Map
        userMap.put(uid, user);
        return user;
    }

    // 根据 uid 查找用户
    public User getUser(String uid) {
        return userMap.get(uid);
    }

    // 根据 uid 删除用户
    public boolean deleteUserById(String uid) {
        return userMap.remove(uid) != null; // 如果移除的对象不为 null，说明删除成功
    }
}