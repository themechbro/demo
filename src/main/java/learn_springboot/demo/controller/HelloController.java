package learn_springboot.demo.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import learn_springboot.demo.model.User;


@RestController
public class HelloController {
    @GetMapping("/")
    public String home(){
        return "Hello from Spring Boot";
    }

    @GetMapping("/greet")
    public String greeting(){
        return "Hello Adrin, How are you?";
    }

    @PostMapping("/Login")
    public String login(@RequestBody User user){
      return "User created: " + user.getName() + ", age: " + user.getAge();
    }
}
