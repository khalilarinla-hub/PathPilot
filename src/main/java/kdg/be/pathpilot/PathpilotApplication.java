package kdg.be.pathpilot;

import kdg.be.pathpilot.domain.User;
import kdg.be.pathpilot.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class PathpilotApplication {



    public static void main(String[] args) {
        SpringApplication.run(PathpilotApplication.class, args);
    }

//    @Bean
//    public CommandLineRunner runner(UserRepository repository, PasswordEncoder encoder) {
//        return args -> {
//            User user = new User();
//            user.setUsername("testuser");
//            user.setPassword(encoder.encode("testpassword")); // Hash the password
//            user.setFullname("Test User");
//            repository.save(user);
//        };
//    }






}
