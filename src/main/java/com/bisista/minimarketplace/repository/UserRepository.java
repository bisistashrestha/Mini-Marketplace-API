package com.bisista.minimarketplace.repository;

import com.bisista.minimarketplace.dto.LoginDto;
import com.bisista.minimarketplace.dto.UserDto;
import com.bisista.minimarketplace.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    @Query("Select u from User u where u.token=:token")
    Optional<User> findByToken(@Param("token") String token);
}
