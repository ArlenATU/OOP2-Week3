package ie.atu.oop2week3;

import org.springframework.web.bind.annotation.*;

    @RestController
    @RequestMapping
public class RequestController {

    @GetMapping("/hello")
        public String hello() { return "Hello World"; }

    @GetMapping("/hello2")
        public String hello2() { return "Hello World2"; }

    @GetMapping("/greet/{name}")
        public String greetByName(@PathVariable String name) { return "Hello " + name; }

    @GetMapping("/details")
        public String details(@RequestParam String name, @RequestParam int age) { return "Name: " + name + ", Age: " + age; }

    @GetMapping("/person")
        public Person getPerson() { return new Person("Denys", 45); }
}
