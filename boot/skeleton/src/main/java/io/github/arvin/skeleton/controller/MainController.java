package io.github.arvin.skeleton.controller;

import io.github.arvin.skeleton.service.LoggedUserManagementService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MainController {
    private final LoggedUserManagementService loggedUserManagementService;

    public MainController(
            LoggedUserManagementService loggedUserManagementService) {
        this.loggedUserManagementService = loggedUserManagementService;
    }
    @RequestMapping("/main")
    public String home(@RequestParam(value = "logout", required = false)  String logout, Model model){
        String username = loggedUserManagementService.getUsername();
        if(logout != null || null == username)
        {
            return "redirect:/";
        }
        model.addAttribute("username", username);
        return "main.html";
    }
}
