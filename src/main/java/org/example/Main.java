package org.example;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController

public class Main {

  private String name =  "Dog";
  private String sound = "Bark";

  public static void main(String[] args) {
    SpringApplication.run(Main.class, args);
  }

  @GetMapping("/animalSound")
  public String getSound(){
    return name + "is" + sound;
  }

}
