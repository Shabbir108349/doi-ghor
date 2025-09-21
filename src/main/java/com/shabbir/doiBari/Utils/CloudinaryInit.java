package com.shabbir.doiBari.Utils;

import com.cloudinary.Cloudinary;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;

@Component
public class CloudinaryInit {

    @Value("${cloudinary.api}")
    private String api;
    @PostConstruct
    public Cloudinary cloudinary(){
        return new Cloudinary(api);
    }
}
