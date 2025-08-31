package com.hms.auth.repo;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.hms.auth.model.User;
public interface UserRepository extends JpaRepository<User, Long> {
  Optional<User> findByUsername(String username);
}
