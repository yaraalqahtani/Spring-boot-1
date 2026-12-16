package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController

public class WelcomeController {
@GetMapping("/name")
    public String name(){
    return "my name is yara";

}
@GetMapping("/age")
public String age(){
    return "my age is 24";
}
@GetMapping("/check")
public String check(){
    return "Everything  ok ";
}
@GetMapping("/health")
public String health(){
    return "Server health is up and running";
}
@GetMapping("/names")
public String [] names(){
    return new String[]{"yara","maha"};

    }


    //Date of first 'Spring Boot' program
    @GetMapping("/date")
    public String date(){
    return "15-dec-2026 is date of your first 'Spring Boot' program ";
    }
    //my hobbies
    @GetMapping("/hobbies")
    public ArrayList<String> hobbies(){
        ArrayList<String> hobbies=new ArrayList<>();
        hobbies.add("swimming");
        hobbies.add("coding");
        return hobbies;
    }
    //positive comments
    @GetMapping("/positiveVibes")
public ArrayList<String>positiveVibes(){
    ArrayList<String>positiveVibes=new ArrayList<>();
    positiveVibes.add("you can do it");
    positiveVibes.add("have a nice day");
    positiveVibes.add("welcome to the future developer");
    return positiveVibes;
}
//my goals
@GetMapping("/myGoals")
public ArrayList<String>myGoals(){
    ArrayList<String>myGoals=new ArrayList<>();
    myGoals.add("professional developer");
    myGoals.add("Rich (: ");
    return myGoals;
}
//my myExpectedSalary in future
@GetMapping("/myExpectedSalary")
public ArrayList<Integer>myExpectedSalary(){
    ArrayList<Integer>myExpectedSalary=new ArrayList<>();
    myExpectedSalary.add(500000);
    myExpectedSalary.add(700000);
    myExpectedSalary.add(1000000);
    return myExpectedSalary;
}
//java Bootcamps Message to the trainer
@GetMapping("/javaBootcampsMessage")
public String javaBootcampsMessage(){
    return "dear trainer your comfort zone ends here !" +
            "  welcome to world of endless debugging <: ";
}
    @GetMapping("/Message")
    public String Message(){
        return "hello";
    }


}
