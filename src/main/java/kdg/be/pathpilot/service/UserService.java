package kdg.be.pathpilot.service;


import kdg.be.pathpilot.domain.CareGiver;
import kdg.be.pathpilot.domain.User;
import kdg.be.pathpilot.dto.UserDto;


public interface UserService {
    User findByUsername(String username);

    CareGiver save(UserDto userDto);

    User findById(int id);



}
