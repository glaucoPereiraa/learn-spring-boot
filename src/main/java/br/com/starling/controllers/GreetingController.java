package br.com.starling.controllers;

import java.util.concurrent.atomic.AtomicLong;

import org.springframework.web.bind.annotation.RestController;

import br.com.starling.model.Greeting;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class GreetingController {

    private static final String tamplate = "Hello, %s, %s!";
    private final AtomicLong counter = new AtomicLong();

    @GetMapping("/greeting")
    public Greeting greeting(@RequestParam(defaultValue = "World") String name, @RequestParam(defaultValue = "World") String name2) {
        return new Greeting(counter.incrementAndGet(),  tamplate.formatted(name, name2) );
    }
}