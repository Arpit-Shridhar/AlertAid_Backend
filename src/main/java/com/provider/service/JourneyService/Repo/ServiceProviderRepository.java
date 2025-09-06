package com.provider.service.JourneyService.Repo;

import com.provider.service.JourneyService.Model.ServiceProvider;
import com.provider.service.JourneyService.constent.HelpType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ServiceProviderRepository extends JpaRepository<ServiceProvider, Long> {
    List<ServiceProvider> findByProviderTypeAndAvailable(HelpType expectedProviderType, boolean b);

    ServiceProvider findByIdAndName(Long providerId, String name);

//    List<ServiceProvider> findByProviderTypeAndAvailableTrue(ServiceProviderType providerType);
}
