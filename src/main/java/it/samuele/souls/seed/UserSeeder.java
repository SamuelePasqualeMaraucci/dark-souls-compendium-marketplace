package it.samuele.souls.seed;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.samuele.souls.model.Area;
import it.samuele.souls.model.User;
import it.samuele.souls.repository.AreaRepository;
import it.samuele.souls.repository.UserRepository;

@Service
public class UserSeeder {

    @Autowired
    private UserRepository userRepository;

    public void seed() {

        if (userRepository.findByEmail("test@test.it").isEmpty()) {
            User test = new User("test", "test@test.it", "test");
            userRepository.save(test);
        }

        if (userRepository.findByEmail("test2@test.it").isEmpty()) {
            User test2 = new User("test2", "test2@test.it", "test");
            userRepository.save(test2);
        }
    }
  }
    		