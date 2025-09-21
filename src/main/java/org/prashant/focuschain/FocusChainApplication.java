package org.prashant.focuschain;

import org.prashant.focuschain.model.User;
import org.prashant.focuschain.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class FocusChainApplication {

	public static void main(String[] args) {
		SpringApplication.run(FocusChainApplication.class, args);
	}

    @Bean
    CommandLineRunner commandLineRunner(UserRepository userRepository, PasswordEncoder passwordEncoder){
        return args -> {
            if(userRepository.count()==0){
                User user = new User();
                user.setUsername("Prashant");
                user.setPassword(passwordEncoder.encode("password"));
                userRepository.save(user);
                System.out.println("Created default user");
            }
        };
    }

}
