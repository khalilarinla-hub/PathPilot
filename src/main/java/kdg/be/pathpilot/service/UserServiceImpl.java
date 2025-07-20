package kdg.be.pathpilot.service;

import jakarta.transaction.Transactional;
import kdg.be.pathpilot.domain.CareGiver;
import kdg.be.pathpilot.domain.User;
import kdg.be.pathpilot.dto.UserDto;
import kdg.be.pathpilot.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final PasswordEncoder passwordEncoder;

    private final UserRepository userRepository;

    public UserServiceImpl(PasswordEncoder passwordEncoder, UserRepository userRepository) {
        super();
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
    }

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    @Transactional
    public CareGiver save(UserDto userDto) {
        System.out.println("Saving user: " + userDto.getUsername());
        CareGiver user = new CareGiver();
        user.setUsername(userDto.getUsername());
        user.setName(userDto.getFullname());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        return userRepository.save(user);
    }
}
