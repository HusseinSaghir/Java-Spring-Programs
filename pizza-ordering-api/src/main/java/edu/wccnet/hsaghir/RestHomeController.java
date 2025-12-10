package edu.wccnet.hsaghir;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RestHomeController {

    @GetMapping("/api")
    public String showApiDocumentation() {
        return "index-rest";
    }
}