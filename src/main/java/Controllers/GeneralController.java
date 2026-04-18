package Controllers;

import Entities.WorkPlace;
import Services.Persist;
import jakarta.annotation.PostConstruct;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GeneralController {
    @Autowired
    private Persist persist;

    @PostConstruct
    public void init(){
    }

    @RequestMapping("/get-user-by-id")
    public User getUserById(long id){
        return persist.loadObject(User.class, id);
    }

    @RequestMapping("/get-wp-by-id")
    public WorkPlace getWpById(long id){
        return persist.loadObject(WorkPlace.class, id);
    }
}
