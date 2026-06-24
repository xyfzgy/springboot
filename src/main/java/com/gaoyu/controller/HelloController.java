package com.gaoyu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

/**
 * @Author：高宇
 * @Description：
 * @Data Created in 2026-06-2417:43
 * @Modified By:
 */
@RestController
public class HelloController {
//    @RequestMapping(value = "hello",method = RequestMethod.GET)
    @GetMapping("hello")
    public String hello(){
        return "Hello SpringBoot";
    }
    
}
