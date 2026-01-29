package example.demoapp.controller;
import org.springframework.web.bind.annotation.RestController; 
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.stereotype.Controller;
//handles request send to the login page

@RestController
class LoginController{
 @RequestMapping("/login")
 //@ResponseBody
public String login()
{
    return "Login....";
}

}