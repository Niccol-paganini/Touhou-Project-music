package com.touhou.gallery;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.touhou.gallery.mapper")
@SpringBootApplication
public class TouhouGalleryApplication {
    public static void main(String[] args) {
        SpringApplication.run(TouhouGalleryApplication.class, args);
    }
}

