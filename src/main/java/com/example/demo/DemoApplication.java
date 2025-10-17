package com.example.demo;

import com.example.demo.model.Person;
import com.example.demo.model.Cal;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication // @Configuration + @ComponentScan + @EnableAutoConfiguration
public class DemoApplication {
    public static void main(String[] args) {
        System.out.println("Running with Java " + System.getProperty("java.version"));
        SpringApplication.run(DemoApplication.class, args);
    }


    // Once connect run the project, open http://localhost:8080/hello
    @RestController
    static class HelloController {
        @GetMapping("/hello")
        public String sayHello() { return "Hello, Spring Boot! This is an awesome demo"; }

        @GetMapping("/echo")
        public String echoGet(@RequestParam String name, @RequestParam String message) {
            return "You sent: " + name + ", " + message;
        }

        @PostMapping("/echo")
        public String echo(@RequestBody Person person) {
//            String message = "Name: " + person.getLastName() + " " + person.getFirstName() +", age " + person.getAge();
            return "Person Name: %s %s, age: %s".formatted(
                    person.getLastName(),
                    person.getFirstName(),
                    person.getAge()
            );
        }
        @PostMapping("/cal")
        public String echo(@RequestBody Cal cal) {
            int num1 = cal.getNum1();
            int num2 = cal.getNum2();
            String operate = cal.getOperate();
            String result = switch (operate) {
                case "+" -> String.valueOf(num1 + num2);
                case "-" -> String.valueOf(num1 - num2);
                case "*" -> String.valueOf(num1 * num2);
                case "/" -> {
                    if (num2 == 0) {
                        yield "Cannot divide by zero";
                    }
                    yield String.valueOf(num1 / num2);
                }
                default -> "Wrong operate";
            };

            return "Test cal: %s %s %s = %s".formatted(
                    num1, operate, num2, result
            );
        }
    }
}

