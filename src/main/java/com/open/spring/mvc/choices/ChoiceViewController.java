package com.open.spring.mvc.choices;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/** Opens the voting page. The page gets its data from ChoiceApiController. */
@Controller
public class ChoiceViewController {

    @GetMapping("/mvc/choices")
    public String choices() {
        return "choices/vote";
    }
}
