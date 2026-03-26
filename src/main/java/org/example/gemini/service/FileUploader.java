package org.example.gemini.service;

import org.example.gemini.config.FileConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Service
public class FileUploader {

    @Autowired
    private FileConfig config;

    public String uploadImg(MultipartFile file, String uid) throws IOException {
        if (file == null || file.isEmpty()) {
            return null;
        }

        String upDir = config.getUploadDir();
        String dirPath = config.getStaticPath() + File.separator + upDir;
        File dir = new File(dirPath);

        System.out.println("准备保存路径: " + dirPath);
        if (!dir.exists()) {
            dir.mkdirs(); // 使用 mkdirs() 递归创建目录
        }

        // 获取原文件名及后缀
        String originalFilename = file.getOriginalFilename();
        String suffix = originalFilename.substring(originalFilename.lastIndexOf('.'));

        // 用 uid 重命名文件
        String fileName = uid + suffix;
        String filePath = dirPath + File.separator + fileName;

        System.out.println("文件绝对路径: " + filePath);

        // 保存文件
        File dest = new File(filePath);
        file.transferTo(dest);

        System.out.println("文件保存成功: " + dest.getAbsolutePath());

        // 返回可以供前端访问的相对路径
        return "/" + upDir + "/" + fileName;
    }
}