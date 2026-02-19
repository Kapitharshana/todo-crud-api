package dev.codeio.helloworld;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class helloWorldController {

    @GetMapping("/hello")
    String sayHelloWorld(){
        return "Hello World!" ;
    }
}
