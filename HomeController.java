package example.demoapp.controller;
import org.springframework.web.bind.annotation.RestController; 
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.stereotype.Controller;
//handles the requests when client send to the server ande respond back

@RestController
class HomeController{
 @RequestMapping("/")
 //@ResponseBody
public String greet()
{
    
    return "Welcome!!!";
}
@RequestMapping("/about")
public String about()
{
    return "Evolve!!";
}

}