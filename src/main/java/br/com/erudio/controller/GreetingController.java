package br.com.erudio.controller;

import br.com.erudio.config.GreetingConfiguration;
import br.com.erudio.model.Greeting;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.atomic.AtomicLong;

@RestController
public class GreetingController {

    private final String template = "%s, %s!";
    private final AtomicLong counter = new AtomicLong();

    @Autowired
    private GreetingConfiguration greetingConfiguration;

    @RequestMapping(value = "/greeting", method = RequestMethod.GET)
    public Greeting greet(@RequestParam(name = "name", defaultValue = "") String name) {
        if(name.isEmpty()) name = greetingConfiguration.getDefaultValue();
        return new Greeting(counter.incrementAndGet(), String.format(this.template, greetingConfiguration.getGreeting(), name));
    }
}
