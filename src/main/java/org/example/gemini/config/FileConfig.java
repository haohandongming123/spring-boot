package org.example.gemini.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FileConfig {

    @Value("${file.static-path}")
    private String staticPath;

    @Value("${file.upload-dir}")
    private String uploadDir;

    // Getter 方法
    public String getStaticPath() {
        return staticPath;
    }

    public String getUploadDir() {
        return uploadDir;
    }

    // Setter 方法（可选）
    public void setStaticPath(String staticPath) {
        this.staticPath = staticPath;
    }

    public void setUploadDir(String uploadDir) {
        this.uploadDir = uploadDir;
    }
}