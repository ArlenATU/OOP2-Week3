package ie.atu.oop2week3;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
    @RestController
    @RequestMapping
public class RequestController {

    @GetMapping("/hello")
        public String hello() {
        return "Hello World";
    }

    @GetMapping("/hello2")
        public String hello2() {
        return "Hello World2";
    }

    @GetMapping("/greet/{name}")
    public String greetByName(@PathVariable String name) {
        return "Hello " + name;
    }



}
