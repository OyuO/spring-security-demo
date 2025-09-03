package org.zy.security;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
class PagesController {

    @RequestMapping("/ott/sent")
    String ottSent() {
        return "ott-sent";
    }

}
