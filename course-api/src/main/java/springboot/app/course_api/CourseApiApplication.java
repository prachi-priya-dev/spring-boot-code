package springboot.app.course_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;



@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
@RestController
public class CourseApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(CourseApiApplication.class, args);
	}
	@GetMapping("/")
	public String helloWorld(){
		return "Hello World Spring Boot";
	}
	@GetMapping("/workout")
	public String getDailyWorkout() {
		return "Run a hard 5k! ";
	}
	@GetMapping("/fortune")
	public String getDailyFortune() {
		return "Today is your lucky day. ";
	}
	
	

}
