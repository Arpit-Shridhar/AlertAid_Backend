package com.provider.service.JourneyService.Repo;

import com.provider.service.JourneyService.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Find all travelers
    User save(User user);

    }
