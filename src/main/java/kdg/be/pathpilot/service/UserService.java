package kdg.be.pathpilot.service;


import kdg.be.pathpilot.domain.User;
import kdg.be.pathpilot.dto.UserDto;
import org.springframework.stereotype.Service;


public interface UserService {
    User findByUsername(String username);

    User save(UserDto userDto);

    void updateProductId(String username, Long product);
}
