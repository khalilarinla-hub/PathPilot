package kdg.be.pathpilot.repository;

import kdg.be.pathpilot.domain.User;
import kdg.be.pathpilot.dto.UserDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {

    User findByUsername(String username);

    User save(UserDto userDto);
}
