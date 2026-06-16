package re.edu.bt3ss2user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import re.edu.bt3ss2user.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}
