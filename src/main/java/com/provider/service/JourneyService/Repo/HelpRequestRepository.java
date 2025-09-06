package com.provider.service.JourneyService.Repo;

import com.provider.service.JourneyService.Model.HelpRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HelpRequestRepository extends JpaRepository<HelpRequest, Long> {
    // Custom queries can go here if needed
}
