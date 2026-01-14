package JavaSpring.Proj1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {

    @GetMapping("/")
    @ResponseBody
    public String hello() {
        return "Hello from Spring Boot!";
    }
    @GetMapping("/greeting")
    public String greeting() {
        return "greeting";
    }

}
