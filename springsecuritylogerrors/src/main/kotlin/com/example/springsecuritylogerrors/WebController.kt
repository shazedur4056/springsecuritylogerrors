package com.example.springsecuritylogerrors

import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping

@Controller
class WebController {

    @GetMapping("/")
    fun home(): String {
        return "home"
    }

    @GetMapping("/login")
    fun login(): String {
        return "login"
    }

    @GetMapping("/admin")
    fun admin(): String {
        return "admin"
    }

    @GetMapping("/access-denied")
    fun accessDenied(): String {
        return "access-denied"
    }
}
