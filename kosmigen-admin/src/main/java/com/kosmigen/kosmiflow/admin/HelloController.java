package com.kosmigen.kosmiflow.admin;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
class HelloController {
    @RequestMapping("/")
    String hello() {
        return "Hello World!";
    }

    @RequestMapping("/calc")
    Result calc(@RequestParam("left") int left, @RequestParam("right") int right) {
        return new Result(left, right, (long) left + right);
    }

    record Result(int left, int right, long answer) {
    }
}
