package com.example.backend.controller; // Defines the package for SPA-related controller logic

import org.springframework.stereotype.Controller; // Imports the Controller annotation for non-REST controllers
import org.springframework.web.bind.annotation.RequestMapping; // Imports RequestMapping for path handling

@Controller // Marks this class as a standard Spring MVC controller (returns views or
            // forwards)
public class SpaController { // Declares the SpaController class for Single Page Application routing

    @RequestMapping(value = "/{path:[^\\.]*}") // Intercepts any URL path that does not contain a dot (excluding static
                                               // files)
    public String redirect() { // Method to handle the redirection/forwarding
        return "forward:/index.html"; // Forwards the request to index.html, allowing Angular to handle the routing
    }
}
