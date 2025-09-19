package com.fullstack.healthproject;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello")
public class HealthController {

    @GetMapping("/helloProgram")
    public String helloProgram(){
        return "Hello from Springboot App";
    }

     @GetMapping("/healthProgram")
    public String healthProgram(){
        return "Hello from Health App";
    }


}
