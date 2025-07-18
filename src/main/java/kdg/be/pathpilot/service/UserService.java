package kdg.be.pathpilot.service;


import kdg.be.pathpilot.domain.CareGiver;
import kdg.be.pathpilot.dto.UserDto;


public interface UserService {
    CareGiver findByUsername(String username);

    CareGiver save(UserDto userDto);

}
