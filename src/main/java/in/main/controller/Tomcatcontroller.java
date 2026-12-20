package in.main.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Tomcatcontroller {
@GetMapping("/docker")
 public String user() {
	 return "Tomcatdeployment running successfully";
 }
}

	