package com.taller1_complexivo.Repository;



import com.taller1_complexivo.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<com.taller1_complexivo.Models.User> findByUsername(String username);
}