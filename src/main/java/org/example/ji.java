package org.example;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ji{

    // 访问根路径 / 就会触发这个方法
    @GetMapping("/")
    public String hello() {
        return "中";
    }
}
