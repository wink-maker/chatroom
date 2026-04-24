package com.chatroom.chatroom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@Configuration
@RestController
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String index() {
        return "聊天室运行成功！访问 /index.html";
    }

    @PostMapping("/user/register")
    public String register(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String nickname
    ) {
        try {
            boolean ok = userService.register(username, password, nickname);
            return ok ? "注册成功" : "注册失败";
        } catch (Exception e) {
            return "用户名已存在";
        }
    }

    @PostMapping("/user/login")
    public Map<String, Object> login(
            @RequestParam String username,
            @RequestParam String password
    ) {
        User user = userService.login(username, password);
        Map<String, Object> map = new HashMap<>();
        if (user != null) {
            map.put("success", true);
            map.put("userId", user.getId());
            map.put("nickname", user.getNickname());
        } else {
            map.put("success", false);
            map.put("msg", "用户名或密码错误");
        }
        return map;
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/**")
                .addResourceLocations("classpath:/static/");
    }
}