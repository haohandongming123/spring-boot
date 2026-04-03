package org.example.gemini.service;

import org.example.gemini.entity.UserInfo;
import org.example.gemini.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private FileUploader fileUploader;

    // 添加用户 (包含头像上传逻辑)
    public UserInfo addUser(UserInfo user, MultipartFile file) throws IOException {
        // 1. 先将基本信息插入数据库。因为配置了 @Options，插入成功后 user 对象的 uid 会被自动赋上自增后的真实ID
        userMapper.insertUser(user);

        // 2. 如果有上传图片，则使用获取到的真实 uid 作为文件名
        if (file != null && !file.isEmpty()) {
            // 需要把 Integer 的 uid 转为 String 传给 FileUploader
            String photoPath = fileUploader.uploadImg(file, String.valueOf(user.getUid()));

            // 3. 把返回的图片路径设置到对象中
            user.setPhotoUrl(photoPath);

            // 4. 更新数据库，把图片路径写进去
            userMapper.updateUser(user);
        }

        return user;
    }

    // 根据 uid 查找用户
    public UserInfo getUser(Integer uid) {
        return userMapper.selectUser(uid);
    }

    // 根据 uid 删除用户
    public boolean deleteUserById(Integer uid) {
        int rows = userMapper.deleteUser(uid);
        return rows > 0; // 如果受影响的行数 > 0，说明删除成功
    }
}