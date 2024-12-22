package kdg.be.pathpilot.service;

import kdg.be.pathpilot.domain.User;
import kdg.be.pathpilot.dto.UserDto;
import kdg.be.pathpilot.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    PasswordEncoder passwordEncoder;

    private UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        super();
        this.userRepository = userRepository;
    }

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public User save(UserDto userDto) {
        User user = new User(userDto.getUsername(), passwordEncoder.encode(userDto.getPassword()),
                userDto.getFullname(),userDto.getProductId());
        return userRepository.save(user);
    }

    @Override
    public void updateProductId(String username, Long productId){
        User user = userRepository.findByUsername(username);
        if(user != null){
            user.setProductId(productId);
            userRepository.save(user);
        }
    }
}
